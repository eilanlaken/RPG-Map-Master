package com.heavybox.jtix.z;

import com.heavybox.jtix.assets.Assets;
import com.heavybox.jtix.collections.Array;
import com.heavybox.jtix.graphics.*;
import com.heavybox.jtix.z.tools_new.Tool_1_Terrain_old;
import org.lwjgl.opengl.GL11;

import static org.lwjgl.opengl.GL11.*;

public class MapTerrain {

    public int width, height;

    private final FrameBuffer terrain; // <- final composite layer image
    final FrameBuffer ground;
    final FrameBuffer liquid;
    final FrameBuffer blendMap;

    public final Camera camera;

    private final Texture[] terrainGrounds = new Texture[12];
    private final Texture[] terrainLiquids = new Texture[5];

    private final Texture terrainSteepness;

    public Texture[] brushesAdd = new Texture[9];
    public Array<Texture> brushes = new Array<>(true, 20);

    private final Shader shader_terrain_brush;
    private final Shader shader_terrain_blend;
    private final Shader shader_terrain;

    private boolean changed = true;

    private final Array<CommandTerrain> commandsBlendMap = new Array<>(true, 100);
    private final Array<CommandTerrain> commandsGround = new Array<>(true, 100);
    private final Array<CommandTerrain> commandsLiquid = new Array<>(true, 100);

    public MapTerrain(int width, int height) {
        this.width = width;
        this.height = height;

        terrain = FrameBufferBuilder.begin()
                .setWidth(width)
                .setHeight(height)
                .addColorAttachment("attachment_0")
                .end(); // <- draw terrain here
        blendMap = FrameBufferBuilder.begin()
                .setWidth(width)
                .setHeight(height)
                .addColorAttachment("attachment_0")
                .end(); // <- draw blend map here
        ground = FrameBufferBuilder.begin()
                .setWidth(width)
                .setHeight(height)
                .addColorAttachment("attachment_0")
                .end(); // <- draw ground textures (grass, roads, stones, ...) here
        liquid = FrameBufferBuilder.begin()
                .setWidth(width)
                .setHeight(height)
                .addColorAttachment("attachment_0")
                .end(); // <- draw liquid textures (water, deep water, lava, ...) here

        camera = new Camera(Camera.Mode.ORTHOGRAPHIC, width, height, 1, 0, 100, 75);

        terrainGrounds[0] = Assets.get("assets/textures-map-terrain/terrain_land_grass_0.jpg");
        terrainGrounds[1] = Assets.get("assets/textures-map-terrain/terrain_land_grass_1.jpg");
        terrainGrounds[2] = Assets.get("assets/textures-map-terrain/terrain_land_grass_2.jpg");
        terrainGrounds[3] = Assets.get("assets/textures-map-terrain/terrain_land_sand_0.jpg");
        terrainGrounds[4] = Assets.get("assets/textures-map-terrain/terrain_land_stone_0.jpg");
        terrainGrounds[5] = Assets.get("assets/textures-map-terrain/terrain_land_stone_1.jpg");
        terrainGrounds[6] = Assets.get("assets/textures-map-terrain/terrain_land_dirt_0.jpg");
        terrainGrounds[7] = Assets.get("assets/textures-map-terrain/terrain_land_dirt_1.jpg");
        terrainGrounds[8] = Assets.get("assets/textures-map-terrain/terrain_land_road_0.jpg");
        terrainGrounds[9] = Assets.get("assets/textures-map-terrain/terrain_land_rocks_0.jpg");
        terrainGrounds[10] = Assets.get("assets/textures-map-terrain/terrain_land_parchment_0.jpg");
        terrainGrounds[11] = Assets.get("assets/textures-map-terrain/terrain_land_parchment_1.jpg");

        terrainLiquids[0] = Assets.get("assets/textures-map-terrain/terrain_liquid_water_0.jpg");
        terrainLiquids[1] = Assets.get("assets/textures-map-terrain/terrain_liquid_water_1.jpg");
        terrainLiquids[2] = Assets.get("assets/textures-map-terrain/terrain_liquid_water_2.jpg");
        terrainLiquids[3] = Assets.get("assets/textures-map-terrain/terrain_liquid_water_3.jpg");
        terrainLiquids[4] = Assets.get("assets/textures-map-terrain/terrain_liquid_water_4.jpg");

        terrainSteepness = Assets.get("assets/textures-map-terrain/terrain_material_rock.jpg");

        Array<String> brushTexturesPaths = Assets.getDirectoryFiles("assets/textures-map-terrain",false);
        brushTexturesPaths.removeIf(path -> !path.contains("brush"));
        brushTexturesPaths.sort();
        for (final String path : brushTexturesPaths) {
            brushes.add(Assets.get(path));
        }

        String terrainVertexShaderSrc = Assets.getFileContent("assets/shaders/terrain.vert");
        String terrainFragmentShaderSrc = Assets.getFileContent("assets/shaders/terrain.frag");
        this.shader_terrain = new Shader(terrainVertexShaderSrc, terrainFragmentShaderSrc);

        String groundVertexShaderSrc = Assets.getFileContent("assets/shaders/terrain-brush.vert");
        String groundFragmentShaderSrc = Assets.getFileContent("assets/shaders/terrain-brush.frag");
        this.shader_terrain_brush = new Shader(groundVertexShaderSrc, groundFragmentShaderSrc);

        String blendVertexShaderSrc = Assets.getFileContent("assets/shaders/terrain-blend.vert");
        String blendFragmentShaderSrc = Assets.getFileContent("assets/shaders/terrain-blend.frag");
        this.shader_terrain_blend = new Shader(blendVertexShaderSrc, blendFragmentShaderSrc);

        Graphics.bindFrameBuffer(blendMap);
        GL11.glClearColor(1,1,1,1);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
    }


    public void executeCommand(Command command) {
        changed = true;

        if (command instanceof CommandTerrain) {
            CommandTerrain cmd = (CommandTerrain) command;
            if (cmd.target == Tool_1_Terrain_old.Target.GROUND) commandsGround.add(cmd);
            if (cmd.target == Tool_1_Terrain_old.Target.LIQUID) commandsLiquid.add(cmd);
            if (cmd.target == Tool_1_Terrain_old.Target.BLEND_MAP) commandsBlendMap.add(cmd);
            return;
        }

    }


    public void redraw(Renderer2D renderer2D) {
        // erase terrain mask
    }

    public void applyChanges(Renderer2D renderer2D) {
        if (!changed) return;

        // render ground image
        Graphics.bindFrameBuffer(ground);
        renderer2D.begin(camera);
        renderer2D.blendingSet(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
        renderer2D.setShader(shader_terrain_brush);
        for (CommandTerrain cmd : commandsGround) {
            int groundIndex = cmd.groundIndex % terrainGrounds.length;
            Texture groundSrcImg = terrainGrounds[groundIndex];
            renderer2D.setShaderUniform("u_texture_reveal", groundSrcImg);
            renderer2D.setShaderUniform("u_width", groundSrcImg.width);
            renderer2D.setShaderUniform("u_height", groundSrcImg.height);
            renderer2D.setColor(cmd.tint);
            renderer2D.drawTexture(brushesAdd[cmd.brushIndex], cmd.x, cmd.y, cmd.deg, cmd.sclX, cmd.sclY);
        }
        renderer2D.end();


        // render liquid image
        Graphics.bindFrameBuffer(liquid);
        renderer2D.begin(camera);
        renderer2D.blendingSet(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
        renderer2D.setShader(shader_terrain_brush);
        for (CommandTerrain cmd : commandsLiquid) {
            int liquidIndex = cmd.liquidIndex % terrainLiquids.length;
            Texture liquidSrcImg = terrainLiquids[liquidIndex];
            renderer2D.setShaderUniform("u_texture_reveal", liquidSrcImg);
            renderer2D.setShaderUniform("u_width", liquidSrcImg.width);
            renderer2D.setShaderUniform("u_height", liquidSrcImg.height);
            renderer2D.setColor(cmd.tint);
            renderer2D.drawTexture(brushesAdd[cmd.brushIndex],cmd.x,cmd.y,cmd.deg,cmd.sclX,cmd.sclY);
        }
        renderer2D.end();

        // render blend map
        Graphics.bindFrameBuffer(blendMap);
        renderer2D.begin(camera);
        renderer2D.blendingSet(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
        renderer2D.setShader(shader_terrain_blend);
        for (CommandTerrain cmd : commandsBlendMap) {
            // the default texture for the brush is painted black. If we are in add mode, we need to invert it to white
            renderer2D.setShaderUniform("u_invert", cmd.add);
            renderer2D.setColor(cmd.tint);
            renderer2D.drawTexture(brushesAdd[cmd.brushIndex],cmd.x,cmd.y,cmd.deg,cmd.sclX,cmd.sclY);
        }
        renderer2D.end();

        // render final image
        Graphics.bindFrameBuffer(terrain);
        GL11.glClearColor(0,0,0,1);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
        renderer2D.begin(camera);
        renderer2D.blendingSet(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ONE_MINUS_SRC_ALPHA);
        renderer2D.setShader(shader_terrain);
        int groundBaseTextureIndex = 0;
        renderer2D.setShaderUniform("u_width_groundBase", terrainGrounds[groundBaseTextureIndex].width);
        renderer2D.setShaderUniform("u_height_groundBase", terrainGrounds[groundBaseTextureIndex].height);
        int liquidBaseTextureIndex = 2;
        renderer2D.setShaderUniform("u_width_liquidBase", terrainLiquids[liquidBaseTextureIndex].width);
        renderer2D.setShaderUniform("u_height_liquidBase", terrainLiquids[liquidBaseTextureIndex].height);
        renderer2D.setShaderUniform("u_texture_ground_base", terrainGrounds[groundBaseTextureIndex]);
        renderer2D.setShaderUniform("u_texture_ground", ground.getDefaultColorAttachment());
        renderer2D.setShaderUniform("u_texture_liquid_base", terrainLiquids[liquidBaseTextureIndex]);
        renderer2D.setShaderUniform("u_texture_liquid", liquid.getDefaultColorAttachment());
        renderer2D.setShaderUniform("u_texture_steepness", terrainSteepness);
        renderer2D.setShaderUniform("u_blendmap_width", blendMap.width);
        renderer2D.setShaderUniform("u_blendmap_height", blendMap.height);
        renderer2D.drawTexture(blendMap.getDefaultColorAttachment(), 0,0,0,1,-1);
        renderer2D.setShader(null);
        renderer2D.end();

        commandsBlendMap.clear();
        commandsGround.clear();
        commandsLiquid.clear();
        changed = false;
    }

    public void clear() {
        Graphics.bindFrameBuffer(blendMap);
        GL11.glClearColor(1,1,1,1);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);

        Graphics.bindFrameBuffer(terrain);
        GL11.glClearColor(0,0,0,0);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
    }

    public int getOrderIndex() {
        return 0;
    }

    public Texture getTexture() {
        return terrain.getDefaultColorAttachment(); // for now.
    }

    public Texture getGroundTexture() {
        return ground.getDefaultColorAttachment();
    }

    public Texture getLiquidTexture() {
        return liquid.getDefaultColorAttachment();
    }

    public Texture getBlendMapTexture() {
        return blendMap.getDefaultColorAttachment();
    }

}

package com.heavybox.jtix.z;

import com.heavybox.jtix.SceneRPGMapMaker;
import com.heavybox.jtix.collections.Array;
import com.heavybox.jtix.collections.ArrayChar;
import com.heavybox.jtix.graphics.Color;
import com.heavybox.jtix.graphics.Renderer2D;
import com.heavybox.jtix.input.InputEventHandler;
import com.heavybox.jtix.input.Keyboard;
import com.heavybox.jtix.input.Mouse;
import org.jetbrains.annotations.NotNull;

public abstract class Tool implements InputEventHandler {

    private static int inputLayers = 0;

    // meta
    public final Map map;
    public final SceneRPGMapMaker scene;
    public final String name;
    public final int inputLayer;

    // state
    public boolean active = false;
    public boolean add    = true; // add or sub, sub = eraser
    public Mode    mode   = Mode.POINT;

    // brush transform
    public float x    = 0;
    public float y    = 0;
    public float deg  = 0;
    public float sclX = 1;
    public float sclY = 1;

    // brush tint
    public Color tint = Color.WHITE.clone();

    public Tool(final SceneRPGMapMaker scene) {
        this.scene = scene;
        this.map = scene.getMap();
        this.name = getClass().getSimpleName().substring(getClass().getSimpleName().lastIndexOf('_') + 1) + " Brush";
        inputLayer = inputLayers;
        inputLayers++;
    }

    public abstract void onChangeParameters();
    public abstract void renderToolOverlay(Renderer2D renderer2D, float x, float y);
    public void update(float delta) {}
    public abstract void onActivate();
    public abstract void onDeactivate();

    public final void activate() {
        this.active = true;
        onActivate();
    }

    public final void deactivate() {
        this.active = false;
        onDeactivate();
    }

    @Override
    public int getInputLayer() {
        return inputLayers;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public boolean mouseButtonsDown(int mouseX, int mouseY, @NotNull Array<Mouse.Button> buttons) {
        return InputEventHandler.super.mouseButtonsDown(mouseX, mouseY, buttons);
    }

    @Override
    public boolean mouseButtonsUp(int mouseX, int mouseY, @NotNull Array<Mouse.Button> buttons) {
        return InputEventHandler.super.mouseButtonsUp(mouseX, mouseY, buttons);
    }

    @Override
    public boolean mouseMoved(int mouseX, int mouseY, int deltaMouseX, int deltaMouseY) {
        return InputEventHandler.super.mouseMoved(mouseX, mouseY, deltaMouseX, deltaMouseY);
    }

    @Override
    public boolean mouseScrolled(float scrollX, float scrollY) {
        return InputEventHandler.super.mouseScrolled(scrollX, scrollY);
    }

    @Override
    public boolean mouseDragged(int mouseX, int mouseY, int deltaMouseX, int deltaMouseY, @NotNull Array<Mouse.Button> buttons) {
        return InputEventHandler.super.mouseDragged(mouseX, mouseY, deltaMouseX, deltaMouseY, buttons);
    }

    @Override
    public boolean keyboardKeysJustPressed(@NotNull Array<Keyboard.Key> keys) {
        System.out.println("ok");
        return InputEventHandler.super.keyboardKeysJustPressed(keys);
    }

    @Override
    public boolean keyboardKeysJustReleased(@NotNull Array<Keyboard.Key> keys) {
        return InputEventHandler.super.keyboardKeysJustReleased(keys);
    }

    @Override
    public boolean keyboardCodepointsTyped(@NotNull ArrayChar codepoints) {
        return InputEventHandler.super.keyboardCodepointsTyped(codepoints);
    }

    public enum Mode {
        POINT,
        LINE,
        CIRCLE,
        POLYGON,
        ;
    }

}

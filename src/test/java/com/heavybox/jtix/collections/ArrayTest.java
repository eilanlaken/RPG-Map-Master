package com.heavybox.jtix.collections;

import com.heavybox.jtix.math.MathUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Objects;

class ArrayTest {

    @Test
    void add() {
    }

    @Test
    void removeIf() {
        Array<String> arr_1 = new Array<>(false, 5);
        arr_1.add("a","b","c","a");
        arr_1.removeIf(s -> s.equals("a"));
        Assertions.assertEquals(arr_1.size, 2);
        Assertions.assertTrue(arr_1.contains("b", true));
        Assertions.assertTrue(arr_1.contains("c", true));
        Assertions.assertFalse(arr_1.contains("a", true));

        Array<String> arr_2 = new Array<>(false, 5);
        arr_2.add("a","a","a","a");
        arr_2.removeIf(s -> s.equals("a"));
        Assertions.assertEquals(arr_2.size, 0);

        Array<String> arr_3 = new Array<>(false, 5);
        arr_3.add("b");
        arr_3.removeIf(s -> s.equals("a"));
        Assertions.assertEquals(arr_3.size, 1);

        Array<String> arr_4 = new Array<>(false, 5);
        arr_4.removeIf(s -> s.equals("a"));
        Assertions.assertEquals(arr_4.size, 0);

        Array<String> arr_5 = new Array<>(false, 5);
        arr_5.add(null,"b","c","a");
        arr_5.removeIf(s -> s == null || s.equals("a") || s.equals("c"));
        Assertions.assertEquals(arr_5.size, 1);
        Assertions.assertTrue(arr_5.contains("b", true));
        Assertions.assertFalse(arr_5.contains("c", true));
        Assertions.assertFalse(arr_5.contains("a", true));

        // ordered removeIf
        // 1. Remove elements from the middle
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3, 4, 5);
            array.removeIf(item -> item == 2 || item == 4);
            Assertions.assertEquals(3, array.size);
            Assertions.assertEquals(1, array.get(0));
            Assertions.assertEquals(3, array.get(1));
            Assertions.assertEquals(5, array.get(2));
        }

        // 2. Remove all elements
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3);
            array.removeIf(item -> true);
            Assertions.assertEquals(0, array.size);
            Assertions.assertTrue(array.isEmpty());
        }

        // 3. Remove no elements
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3);
            array.removeIf(item -> false);
            Assertions.assertEquals(3, array.size);
            Assertions.assertEquals(1, array.get(0));
            Assertions.assertEquals(2, array.get(1));
            Assertions.assertEquals(3, array.get(2));
        }

        // 4. Remove duplicate elements
        {
            Array<Integer> array = new Array<>(true, 1, 2, 2, 3, 2);
            array.removeIf(item -> item == 2);
            Assertions.assertEquals(2, array.size);
            Assertions.assertEquals(1, array.get(0));
            Assertions.assertEquals(3, array.get(1));
        }

        // 5. Handle null elements
        {
            Array<String> array = new Array<>(true, "A", null, "B", null, "C");
            array.removeIf(Objects::isNull);
            Assertions.assertEquals(3, array.size);
            Assertions.assertEquals("A", array.get(0));
            Assertions.assertEquals("B", array.get(1));
            Assertions.assertEquals("C", array.get(2));
        }
    }



    @Test
    void testAdd() {
    }

    @Test
    void testAdd1() {
    }

    @Test
    void testAdd2() {
    }

    @Test
    void addAll() {
    }

    @Test
    void testAddAll() {
    }

    @Test
    void testAddAll1() {
    }

    @Test
    void testAddAll2() {
    }

    @Test
    void get() {
    }

    @Test
    void testGet() {
    }

    @Test
    void getCyclic() {
    }

    @Test
    void set() {
        Array<Integer> arr1 = new Array<>(5);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> arr1.set(0, 1,  false));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> arr1.set(2, 1,  false));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> arr1.set(-1, 1, false));

        Array<Integer> arr2 = new Array<>(1);
        arr2.add(1);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> arr2.set(-1, 1,  false));
        Assertions.assertDoesNotThrow(() -> arr2.set(0, 2, false));
        Assertions.assertEquals(2, arr2.get(0));
        Assertions.assertEquals(1, arr2.size);

        Array<Integer> arr3 = new Array<>(1);
        arr3.add(0,1,2,3);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> arr3.set(-1, 7,  true));
        Assertions.assertDoesNotThrow(() -> arr3.set(2, 7, true));
        Assertions.assertEquals(7, arr3.get(2));
        Assertions.assertEquals(4, arr3.size);

        Assertions.assertDoesNotThrow(() -> arr3.set(10, 7, true));
        Assertions.assertEquals(7, arr3.get(10));
        Assertions.assertEquals(11, arr3.size);
        Assertions.assertNull(arr3.get(4));
        Assertions.assertNull(arr3.get(5));
        Assertions.assertNull(arr3.get(6));
        Assertions.assertNull(arr3.get(7));
        Assertions.assertNull(arr3.get(8));
        Assertions.assertNull(arr3.get(9));

        Assertions.assertDoesNotThrow(() -> arr3.set(7, 7, true));
        Assertions.assertEquals(7, arr3.get(7));
        Assertions.assertEquals(11, arr3.size);

        arr3.clear();
        Assertions.assertDoesNotThrow(() -> arr3.set(7, 7, true));
    }

    @Test
    void insert() {
        Array<Integer> a1 = new Array<>();
        a1.addAll(0,1,2,3,4);
        a1.insert(0, -15);
        System.out.println(a1);
    }

    @Test
    void swap() {
    }

    @Test
    void contains() {
    }

    @Test
    void containsAll() {
    }

    @Test
    void containsAny() {
    }

    @Test
    void containsDuplicates() {
        Object a1 = new Object();
        Object a2 = new Object();
        Object a3 = new Object();
        Object a4 = new Object();
        Object a5 = new Object();

        Array<Object> arr1 = new Array<>();
        arr1.add(a1);
        arr1.add(a1);
        Assertions.assertTrue(arr1.containsDuplicates(true));

        Array<Object> arr2 = new Array<>();
        arr2.add(a1);
        arr2.add(a2);
        Assertions.assertFalse(arr2.containsDuplicates(true));

        Array<Object> arr3 = new Array<>();
        arr3.add(a1);
        arr3.add(a2);
        arr3.add(a3);
        arr3.add(a4);
        arr3.add(a5);
        Assertions.assertFalse(arr3.containsDuplicates(true));

        Array<Object> arr4 = new Array<>();
        arr4.add(null);
        arr4.add(a2);
        Assertions.assertFalse(arr4.containsDuplicates(true));

        Array<Object> arr5 = new Array<>();
        arr5.add(null);
        arr5.add(null);
        Assertions.assertTrue(arr5.containsDuplicates(true));

        Array<Object> arr6 = new Array<>();
        Assertions.assertFalse(arr6.containsDuplicates(true));
    }

    @Test
    void indexOf() {
    }

    @Test
    void removeValue() {
    }

    @Test
    void removeIndex() {
    }

    @Test
    void removeAll() {
        // 1. Ordered array, identity removal
        {
            Array<String> array = new Array<>(true, 5);
            String a = new String("A");
            String b = new String("B");
            String c = new String("C");
            array.addAll(a, b, c);
            Array<String> toRemove = new Array<>();
            toRemove.add(b);
            Assertions.assertTrue(array.removeAll(toRemove, true));
            Assertions.assertEquals(2, array.size);
            Assertions.assertSame(a, array.get(0));
            Assertions.assertSame(c, array.get(1));
        }

        // 2. Ordered array, equality removal
        {
            Array<String> array = new Array<>(true, "A", "B", "C");
            Assertions.assertTrue(array.removeAll(new Array<>(false, new String("B")), false));
            Assertions.assertEquals(new Array<>(true,"A", "C"), array);
        }

        // 3. Unordered array, identity removal
        {
            Array<String> array = new Array<>(false);
            String a = new String("A");
            String b = new String("B");
            String c = new String("C");
            array.addAll(a, b, c);
            Assertions.assertTrue(array.removeAll(new Array<>(true, b), true));
            Assertions.assertEquals(2, array.size);
            Assertions.assertSame(a, array.get(0));
            Assertions.assertSame(c, array.get(1));
        }

        // 4. Unordered array, equality removal
        {
            Array<String> array = new Array<>(false, "A", "B", "C");

            Assertions.assertTrue(array.removeAll(new Array<>(true, new String("B")), false));
            Assertions.assertEquals(2, array.size);
            Assertions.assertFalse(array.contains("B", false));
        }

        // 5. Remove multiple different elements
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3, 4, 5);

            Assertions.assertTrue(array.removeAll(new Array<>(true, 2, 4), false));
            Assertions.assertEquals(3, array.size);
            Assertions.assertEquals(1, array.get(0));
            Assertions.assertEquals(3, array.get(1));
            Assertions.assertEquals(5, array.get(2));
        }

        // 6. Duplicate elements in destination
        {
            Array<Integer> array = new Array<>(true, 1, 2, 2, 3, 2);

            Assertions.assertTrue(array.removeAll(new Array<>(true, 2, 2), false));
            Assertions.assertEquals(2, array.size);
            Assertions.assertEquals(1, array.get(0));
            Assertions.assertEquals(3, array.get(1));
        }

        // 7. Empty source array
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3);

            Assertions.assertFalse(array.removeAll(new Array<>(true), false));
            Assertions.assertEquals(3, array.size);
        }

        // 8. No matching elements
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3);

            Assertions.assertFalse(array.removeAll(new Array<>(true, 4, 5), false));
            Assertions.assertEquals(3, array.size);
        }

        // 9. Null elements
        {
            Array<String> array = new Array<>(true, "A", null, "B", null);

            Assertions.assertTrue(array.removeAll(new Array<>(true, (String) null), false));
            Assertions.assertEquals(2, array.size);
            Assertions.assertEquals("A", array.get(0));
            Assertions.assertEquals("B", array.get(1));
        }

        // 10. Remove everything
        {
            Array<Integer> array = new Array<>(true, 1, 2, 3);

            Assertions.assertTrue(array.removeAll(new Array<>(true, 1, 2, 3), false));
            Assertions.assertEquals(0, array.size);
            Assertions.assertTrue(array.isEmpty());
        }

    }

    @Test
    void pop() {
    }

    @Test
    void peek() {
    }

    @Test
    void first() {
    }

    @Test
    void notEmpty() {
    }

    @Test
    void isEmpty() {
    }

    @Test
    void clear() {
    }

    @Test
    void pack() {
    }

    @Test
    void ensureCapacity() {
    }

    @Test
    void setSize() {
    }

    @Test
    void resize() {
    }

    @Test
    void sort() {
        Array<Float> array = new Array<>();
        array.add(5f);
        array.add(-1f);
        array.add(2f);
        array.add(0f);
        array.add(0f);
        array.sort();
        Assertions.assertEquals(-1f, array.get(0), MathUtils.FLOAT_ROUNDING_ERROR);
        Assertions.assertEquals(0f, array.get(1), MathUtils.FLOAT_ROUNDING_ERROR);
        Assertions.assertEquals(0f, array.get(2), MathUtils.FLOAT_ROUNDING_ERROR);
        Assertions.assertEquals(2f, array.get(3), MathUtils.FLOAT_ROUNDING_ERROR);
        Assertions.assertEquals(5f, array.get(4), MathUtils.FLOAT_ROUNDING_ERROR);
    }

    @Test
    void testSort() {
    }

    @Test
    void reverse() {
    }

    @Test
    void shuffle() {

    }

    @Test
    void removeDuplicates() {
        Array<Object> arr1 = new Array<>();
        Assertions.assertDoesNotThrow(() -> arr1.removeDuplicates(true));

        Array<Object> arr2 = new Array<>();
        arr2.add(null);
        arr2.add(null);
        arr2.removeDuplicates(true);
        Assertions.assertEquals(1, arr2.size);

        Array<Object> arr3 = new Array<>();
        arr3.add(new Object());
        arr3.add(new Object());
        arr3.add(new Object());
        arr3.removeDuplicates(true);
        arr3.removeDuplicates(true);
        Assertions.assertEquals(3, arr3.size);

        Array<Object> arr4 = new Array<>();
        Object obj1 = new Object();
        arr4.add(obj1);
        arr4.add(obj1);
        arr4.add(obj1);
        arr4.add(null);
        arr4.removeDuplicates(true);
        Assertions.assertEquals(2, arr4.size);

        Array<Integer> arr5 = new Array<>();
        arr5.add(5);
        arr5.add(5);
        arr5.add(5);
        arr5.removeDuplicates(true);
        Assertions.assertEquals(1, arr5.size);
    }

    @Test
    void truncate() {
    }

    @Test
    void random() {
    }

    @Test
    void toArray() {
    }

    @Test
    void testToArray() {
    }

    @Test
    void testEquals() {
    }
}
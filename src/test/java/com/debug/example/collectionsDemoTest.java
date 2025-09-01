package com.debug.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class collectionsDemoTest {
    private final CollectionsDemo demo = new CollectionsDemo();

    @Test
    void testCreateList() {
        List<String> list = demo.createList();
        assertEquals(3, list.size());
        assertTrue(list.contains("Apple"));
        assertFalse(list.contains("Grapes"));
    }

    @Test
    void testCreateSet() {
        Set<String> set = demo.createSet();
        assertEquals(2, set.size());
        assertTrue(set.contains("Dog"));
        assertTrue(set.contains("Cat"));
    }

    @Test
    void testCreateMap() {
        Map<Integer, String> map = demo.createMap();
        assertEquals(3, map.size());
        assertEquals("One", map.get(1));
        assertNull(map.get(4));
    }

    @Test
    void testContainsElement() {
        List<String> list = demo.createList();
        assertTrue(demo.containsElement(list, "Apple"));
        assertFalse(demo.containsElement(list, "Mango"));
    }

    @Test
    void testFruitList() {
        List<String> fruits = demo.getFruitList();

        assertNotNull(fruits);
        assertEquals(3, fruits.size());
        assertTrue(fruits.contains("Apple"));
        assertEquals("Banana", fruits.get(1));
    }

    @Test
    void testUniqueNumbers() {
        Set<Integer> numbers = demo.getUniqueNumbers();

        assertNotNull(numbers);
        assertEquals(2, numbers.size());
        assertTrue(numbers.contains(10));
        assertTrue(numbers.contains(20));
    }

    @Test
    void testCountryCapitalMap() {
        Map<String, String> map = demo.getCountryCapitalMap();

        assertNotNull(map);
        assertEquals(3, map.size());
        assertEquals("New Delhi", map.get("India"));
        assertTrue(map.containsKey("Japan"));
        assertFalse(map.containsKey("Germany"));
    }
}

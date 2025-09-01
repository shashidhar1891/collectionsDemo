package com.debug.example;
import java.util.*;

public class CollectionsDemo {

    public List<String> createList() {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        return list;
    }

    public Set<String> createSet() {
        Set<String> set = new HashSet<>();
        set.add("Dog");
        set.add("Cat");
        set.add("Dog");
        return set;
    }

    public Map<Integer, String> createMap() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        return map;
    }

    public boolean containsElement(List<String> list, String element) {
        return list.contains(element);
    }

    public List<String> getFruitList() {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        return fruits;
    }

    public Set<Integer> getUniqueNumbers() {
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        return numbers;
    }

    public Map<String, String> getCountryCapitalMap() {
        Map<String, String> map = new HashMap<>();
        map.put("USA", "Washington DC");
        map.put("India", "New Delhi");
        map.put("Japan", "Tokyo");
        return map;
    }

}

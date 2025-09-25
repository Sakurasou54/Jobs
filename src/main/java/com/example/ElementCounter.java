package com.example;

import java.util.*;

public class ElementCounter {
    public static <T> Map<T, Integer> countElements(T[] elements) {
        Map<T, Integer> countMap = new HashMap<>();

        if (elements == null) {
            return countMap;
        }

        for (T element : elements) {
            countMap.put(element, countMap.getOrDefault(element, 0) + 1);
        }

        return countMap;
    }
}

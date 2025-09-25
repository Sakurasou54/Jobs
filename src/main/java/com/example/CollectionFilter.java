package com.example;

import java.lang.reflect.Array;

// Интерфейс Filter
interface Filter<T> {
    T apply(T o);
}

public class CollectionFilter {

    // Метод filter с параметризацией типа
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        if (array == null || filter == null) {
            throw new IllegalArgumentException("Массив и фильтр не могут быть null");
        }

        // Создаем новый массив того же типа, что и входной массив
        @SuppressWarnings("unchecked")
        T[] result = (T[]) Array.newInstance(array.getClass().getComponentType(), array.length);

        int resultIndex = 0;
        for (int i = 0; i < array.length; i++) {
            T filteredElement = filter.apply(array[i]);
            if (filteredElement != null) {
                result[resultIndex++] = filteredElement;
            }
        }

        // Возвращаем массив нужного размера (обрезаем null элементы в конце)
        return java.util.Arrays.copyOf(result, resultIndex);
    }

    // Пример использования
    public static void main(String[] args) {
        // Пример 1: Фильтрация строк
        String[] strings = {"hello", "world", "java", "programming"};

        Filter<String> toUpperCaseFilter = new Filter<String>() {
            @Override
            public String apply(String o) {
                return o.toUpperCase();
            }
        };

        String[] filteredStrings = filter(strings, toUpperCaseFilter);
        System.out.println("Фильтрация строк: " + java.util.Arrays.toString(filteredStrings));

        // Пример 2: Фильтрация чисел
        Integer[] numbers = {1, 2, 3, 4, 5};

        Filter<Integer> doubleFilter = new Filter<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o * 2;
            }
        };

        Integer[] filteredNumbers = filter(numbers, doubleFilter);
        System.out.println("Фильтрация чисел: " + java.util.Arrays.toString(filteredNumbers));

        // Пример 3: Фильтрация с условием (только четные числа)
        Filter<Integer> evenFilter = new Filter<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o % 2 == 0 ? o : null; // Возвращаем null для нечетных чисел
            }
        };

        Integer[] evenNumbers = filter(numbers, evenFilter);
        System.out.println("Только четные числа: " + java.util.Arrays.toString(evenNumbers));
    }
}

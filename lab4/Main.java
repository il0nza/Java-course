package lab4;

import java.util.Scanner;
import java.util.Set;

import lab4.containers.Box;
import lab4.containers.Storage;
import lab4.geometry.Point;
import lab4.geometry.Point3D;
import lab4.interfaces.CollectionCreator;
import lab4.interfaces.ElementAdder;
import lab4.interfaces.Reducer;
import lab4.interfaces.Tester;
import lab4.interfaces.Transformer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "Cp866");
        Input input = new Input();
        boolean run = true;
        int choice, choice_m;

        while (run) {
            System.out.println();
            System.out.print("""
                    Выберите задание:
                        1 - Задание 1.
                        2 - Задание 2.
                        3 - Задание 3.
                        0 - Выход
                      """);
            choice = input.readInt(sc, "Ваш выбор: ", 0, 3);
            switch (choice) {
                case 1:
                    System.out.println();
                    System.out.print("""
                            Выберите задачу:
                                1 - Задача 1.1 Обобщенная коробка
                                2 - Задача 1.2 Хранилище
                              """);
                    choice_m = input.readInt(sc, "Ваш выбор: ", 1, 2);
                    switch (choice_m) {
                        case 1:
                            testBox(sc, input);
                            break;
                        case 2:
                            testStorage(sc, input);
                            break;
                        default:
                            System.out.println("Неверный пункт меню");
                            break;
                    }
                    break;
                case 2:
                    testPoint(sc, input);
                    break;
                case 3:
                    System.out.println();
                    System.out.print("""
                            Выберите задачу:
                                1 - Задача 3.1 Функция
                                2 - Задача 3.2 Фильтр
                                3 - Задача 3.3 Сокращение
                                4 - Задача 3.4 Коллекционирование
                              """);
                    choice_m = input.readInt(sc, "Ваш выбор: ", 1, 4);
                    switch (choice_m) {
                        case 1:
                            testFunction(sc, input);
                            break;
                        case 2:
                            testFilter(sc, input);
                            break;
                        case 3:
                            testReduce(sc, input);
                            break;
                        case 4:
                            testCollect(sc, input);
                            break;
                        default:
                            System.out.println("Неверный пункт меню");
                            break;
                    }
                    break;
                case 0:
                    run = false;
                    break;
                default:
                    System.out.println("Неверный пункт меню. Попробуйте снова.");
                    break;
            }
        }
    }

    // задача 1.1
    private static void extractAndPrint(Box<Integer> box) {
        Integer value = box.get();
        System.out.println("\nМетод извлек из коробки значение: " + value);
    }

    private static void testBox(Scanner sc, Input input) {
        System.out.println("\nЗадача 1.1: Обобщенная коробка ");
        Box<Integer> intBox = new Box<>();
        System.out.println("Создано: " + intBox + " (заполнена: " + intBox.isFull() + ")");

        boolean inBoxMenu = true;
        while (inBoxMenu) {
            System.out.println();
            System.out.print("""
                    Действия с коробкой:
                        1 - Положить число в коробку
                        2 - Извлечь число из коробки
                        3 - Показать состояние коробки
                        0 - Назад в главное меню
                    """);
            int action = input.readInt(sc, "Выберите действие: ", 0, 3);
            switch (action) {
                case 1:
                    int val = input.readInt(sc, "\nВведите целое число для помещения в коробку: ", Integer.MIN_VALUE,
                            Integer.MAX_VALUE);
                    try {
                        intBox.put(val);
                        System.out.println("Число " + val + " успешно помещено в коробку.");
                    } catch (IllegalStateException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 2:
                    if (!intBox.isFull()) {
                        System.out.println("\nКоробка пуста!");
                    }
                    extractAndPrint(intBox);
                    break;
                case 3:
                    System.out.println("\nСостояние коробки: " + intBox + " (заполнена: " + intBox.isFull() + ")");
                    break;
                case 0:
                    inBoxMenu = false;
                    break;
            }
        }
    }

    // задача 1.2
    private static <T> void printFromStorage(Storage<T> storage, T alternative) {
        T result = storage.get(alternative);
        System.out.println(storage + " (альтернатива: " + alternative + ") -> Результат: " + result);
    }

    private static void testStorage(Scanner sc, Input input) {
        System.out.println("\nЗадача 1.2: Хранилище без null");

        Storage<Integer> nullIntStorage = new Storage<>(null);
        printFromStorage(nullIntStorage, 0);

        Storage<Integer> intStorage = new Storage<>(99);
        printFromStorage(intStorage, -1);

        Storage<String> nullStrStorage = new Storage<>(null);
        printFromStorage(nullStrStorage, "default");

        Storage<String> strStorage = new Storage<>("hello");
        printFromStorage(strStorage, "hello world");
    }

    // задача 2
    private static void putPoint3DToBox(Box<? super Point3D> box, double x, double y, double z) {
        box.put(new Point3D(x, y, z));
    }

    private static void testPoint(Scanner sc, Input input) {
        System.out.println("\nЗадача 2.3: Начало отсчета\n");

        System.out.println("Введите координаты трехмерной точки:");
        double x = input.readDouble(sc, "X: ");
        double y = input.readDouble(sc, "Y: ");
        double z = input.readDouble(sc, "Z: ");

        // передача коробок с тремя разными параметризациями
        Box<Point3D> box3D = new Box<>();
        Box<Point> box2D = new Box<>();
        Box<Object> boxObj = new Box<>();

        putPoint3DToBox(box3D, x, y, z);
        putPoint3DToBox(box2D, x, y, z);
        putPoint3DToBox(boxObj, x, y, z);

        System.out.println("\nКоробка <Point3D>: " + box3D);
        System.out.println("Коробка <Point>:   " + box2D);
        System.out.println("Коробка <Object>:  " + boxObj);
    }

    // задача 3ю1
    private static <T, P> List<P> transformList(List<T> list, Transformer<T, P> transformer) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(transformer.apply(item));
        }
        return result;
    }

    private static void testFunction(Scanner sc, Input input) {
        System.out.println("\n1. Преобразование строк в их длины:");
        int strCount = input.readInt(sc, "Сколько строк вы хотите ввести? ", 1, 10);
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < strCount; i++) {
            String s = input.readText(sc, "Введите строку " + (i + 1) + ": ");
            strings.add(s);
        }
        List<Integer> lengths = transformList(strings, s -> s.length());
        System.out.println("\nИсходный список строк: " + strings);
        System.out.println("Результат: " + lengths);

        System.out.println("\n2. Преобразование отрицательных чисел в положительные:");
        int numCount = input.readInt(sc, "Сколько чисел вы хотите ввести? ", 1, 20);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < numCount; i++) {
            int num = input.readInt(sc, "Введите число " + (i + 1) + ": ");
            numbers.add(num);
        }
        List<Integer> absNums = transformList(numbers, n -> Math.abs(n));
        System.out.println("\nИсходный список чисел: " + numbers);
        System.out.println("Результат: " + absNums);

        System.out.println("\n3. Поиск максимального значения в каждом массиве:");
        int arrCount = input.readInt(sc, "Сколько массивов вы хотите ввести? ", 1, 10);
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < arrCount; i++) {
            int len = input.readInt(sc, "\nВведите размер массива " + (i + 1) + ": ", 1, 10);
            int[] arr = new int[len];
            for (int j = 0; j < len; j++) {
                arr[j] = input.readInt(sc, "  Элемент [" + j + "]: ");
            }
            arrays.add(arr);
        }

        List<Integer> maxValues = transformList(arrays, arr -> {
            int max = arr[0];
            for (int num : arr) {
                if (num > max) {
                    max = num;
                }
            }
            return max;
        });

        System.out.println("\nИсходный список массивов: ");
        for (int[] arr : arrays) {
            System.out.println(Arrays.toString(arr) + " ");
        }
        System.out.println("\nРезультат: " + maxValues);
    }

    // задача 3ю2
    private static <T> List<T> filterList(List<T> list, Tester<T> tester) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (tester.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    private static void testFilter(Scanner sc, Input input) {
        System.out.println("\n1. Фильтрация строк (оставить длиной не менее 3 символов):");
        int strCount = input.readInt(sc, "Сколько строк вы хотите ввести? ", 1, 10);
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < strCount; i++) {
            strings.add(input.readText(sc, "Введите строку " + (i + 1) + ": "));
        }
        List<String> fStrings = filterList(strings, s -> s.length() >= 3);
        System.out.println("\nИсходный список строк: " + strings);
        System.out.println("Результат фильтрации:  " + fStrings);

        System.out.println("\n2. Фильтрация чисел (оставить только отрицательные):");
        int numCount = input.readInt(sc, "Сколько чисел вы хотите ввести? ", 1, 10);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < numCount; i++) {
            numbers.add(input.readInt(sc, "Введите число " + (i + 1) + ": "));
        }
        List<Integer> negativeNums = filterList(numbers, n -> n < 0);
        System.out.println("\nИсходный список чисел: " + numbers);
        System.out.println("Результат фильтрации:  " + negativeNums);

        System.out.println("\n3. Фильтрация массивов (оставить массивы без положительных элементов):");
        int arrCount = input.readInt(sc, "Сколько массивов вы хотите ввести? ", 1, 10);
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < arrCount; i++) {
            int len = input.readInt(sc, "Введите размер массива " + (i + 1) + ": ", 1, 10);
            int[] arr = new int[len];
            for (int j = 0; j < len; j++) {
                arr[j] = input.readInt(sc, "  Элемент [" + j + "]: ");
            }
            arrays.add(arr);
        }

        List<int[]> resultArrays = filterList(arrays, arr -> {
            for (int num : arr) {
                if (num > 0) {
                    return false;
                }
            }
            return true;
        });

        System.out.println("\nИсходный список массивов: ");
        for (int[] arr : arrays) {
            System.out.println(Arrays.toString(arr) + " ");
        }
        System.out.println("\nРезультат фильтрации: ");
        for (int[] arr : resultArrays) {
            System.out.println(Arrays.toString(arr) + " ");
        }
        System.out.println();
    }

    // задача 3ю3
    private static <T> T reduceList(List<T> list, Reducer<T> reducer, T defaultValue) {
        if (list == null || list.isEmpty()) {
            return defaultValue;
        }
        T result = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            result = reducer.apply(result, list.get(i));
        }
        return result;
    }

    private static void testReduce(Scanner sc, Input input) {
        System.out.println("\n1. Склейка строк в одну строку:");
        int strCount = input.readInt(sc, "Сколько строк вы хотите ввести? ", 0, 20);
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < strCount; i++) {
            strings.add(input.readText(sc, "Введите строку " + (i + 1) + ": "));
        }
        String combinedString = reduceList(strings, (s1, s2) -> s1 + s2, "");
        System.out.println("\nИсходный список строк: " + strings);
        System.out.println("Результат сокращения: " + combinedString);

        System.out.println("\n2. Сумма всех чисел списка:");
        int numCount = input.readInt(sc, "Сколько чисел вы хотите ввести? ", 0, 20);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < numCount; i++) {
            numbers.add(input.readInt(sc, "Введите число " + (i + 1) + ": "));
        }
        Integer sum = reduceList(numbers, (a, b) -> a + b, 0);
        System.out.println("\nИсходный список чисел: " + numbers);
        System.out.println("Результат (сумма): " + sum);

        System.out.println("\n3. Общее количество элементов в списке списков:");
        int listsCount = input.readInt(sc, "Сколько вложенных списков ввести? ", 0, 10);
        List<List<Integer>> listOfLists = new ArrayList<>();
        for (int i = 0; i < listsCount; i++) {
            int innerSize = input.readInt(sc, "Размер списка " + (i + 1) + ": ", 0, 20);
            List<Integer> innerList = new ArrayList<>();
            for (int j = 0; j < innerSize; j++) {
                innerList.add(input.readInt(sc, "  Элемент [" + j + "]: "));
            }
            listOfLists.add(innerList);
        }

        List<Integer> sizes = transformList(listOfLists, inner -> inner.size());
        Integer totalElements = reduceList(sizes, (a, b) -> a + b, 0);

        System.out.println("\nИсходный список списков: " + listOfLists);
        System.out.println("Общее количество элементов: " + totalElements);
    }

    // задача 3.4
    private static <T, P> P collectList(List<T> list, CollectionCreator<P> creator, ElementAdder<P, T> adder) {
        P result = creator.create();
        for (T item : list) {
            adder.add(result, item);
        }
        return result;
    }

    private static void testCollect(Scanner sc, Input input) {        
        System.out.println("\n1. Разбиение чисел на положительные и отрицательные:");
        int numCount = input.readInt(sc, "Сколько чисел вы хотите ввести? ", 1, 15);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < numCount; i++) {
            numbers.add(input.readInt(sc, "Введите число " + (i + 1) + ": "));
        }

        List<List<Integer>> splitNumbers = collectList(
                numbers,
                () -> Arrays.asList(new ArrayList<>(), new ArrayList<>()),
                (lists, num) -> {
                    if (num > 0) {
                        lists.get(0).add(num);
                    } else if (num < 0) {
                        lists.get(1).add(num);
                    }
                });
        System.out.println("\nИсходный список чисел: " + numbers);
        System.out.println("Положительные: " + splitNumbers.get(0));
        System.out.println("Отрицательные: " + splitNumbers.get(1));


        System.out.println("\n2. Группировка строк по длине:");
        int strCount = input.readInt(sc, "Сколько строк вы хотите ввести? ", 1, 10);
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < strCount; i++) {
            strings.add(input.readText(sc, "Введите строку " + (i + 1) + ": "));
        }

        List<List<String>> groupedByLength = collectList(
                strings,
                () -> new ArrayList<>(),
                (groups, str) -> {
                    for (List<String> group : groups) {
                        if (group.get(0).length() == str.length()) {
                            group.add(str);
                            return;
                        }
                    }
                    List<String> newGroup = new ArrayList<>();
                    newGroup.add(str);
                    groups.add(newGroup);
                });
        System.out.println("\nИсходный список строк: " + strings);
        System.out.println("Группы по длине: " + groupedByLength);

        
        System.out.println("\n3. Получение набора уникальных строк (без дубликатов):");
        int dupCount = input.readInt(sc, "Сколько строк вы хотите ввести? ", 1, 10);
        List<String> stringsWithDups = new ArrayList<>();
        for (int i = 0; i < dupCount; i++) {
            stringsWithDups.add(input.readText(sc, "Введите строку " + (i + 1) + ": "));
        }

        Set<String> uniqueStrings = collectList(
                stringsWithDups,
                () -> new HashSet<>(),
                (set, str) -> set.add(str));
        System.out.println("\nИсходный список: " + stringsWithDups);
        System.out.println("Уникальные: " + uniqueStrings);
    }

}

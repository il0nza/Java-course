package lab4;

import java.util.Scanner;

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

                            break;
                        case 2:

                            break;
                        case 3:

                            break;
                        case 4:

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
    // Метод с ограничением снизу (? super Point3D) — принимает Box<Point3D>, Box<Point> и Box<Object>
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
}

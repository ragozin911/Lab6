package Lr6;

import java.util.Scanner;

public class Lr6_Ex3 {
    public static int max(int... numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Нет чисел для обработки");
        }
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static int min(int... numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Нет чисел для обработки");
        }
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static double average(int... numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Нет чисел для обработки");
        }
        long sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }

    public static void processArray(int[] array) {
        if (array.length == 0) {
            System.out.println("Массив пуст!");
            return;
        }
        System.out.println("Максимальное значение: " + max(array));
        System.out.println("Минимальное значение: " + min(array));
        System.out.println("Среднее значение: " + String.format("%.2f", average(array)));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Программа для вычисления статистики чисел");
        System.out.println("Вы можете ввести числа через пробел или задать массив");

        while (true) {
            System.out.print("\nВыберите способ ввода (1 - через пробел, 2 - массив, 0 - выход): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите числа через пробел: ");
                    String input = scanner.nextLine();
                    try {
                        String[] parts = input.trim().split("\\s+");
                        int[] numbers = new int[parts.length];
                        for (int i = 0; i < parts.length; i++) {
                            numbers[i] = Integer.parseInt(parts[i]);
                        }
                        System.out.println("Результаты:");
                        System.out.println("Максимальное значение: " + max(numbers));
                        System.out.println("Минимальное значение: " + min(numbers));
                        System.out.println("Среднее значение: " + String.format("%.2f", average(numbers)));
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: введите только целые числа!");
                    }
                    break;

                case 2:
                    System.out.print("Сколько чисел будет в массиве? ");
                    int size = scanner.nextInt();
                    scanner.nextLine();
                    if (size <= 0) {
                        System.out.println("Размер массива должен быть положительным!");
                        continue;
                    }
                    int[] array = new int[size];
                    System.out.println("Введите числа по одному:");
                    for (int i = 0; i < size; i++) {
                        System.out.print("Число " + (i + 1) + ": ");
                        array[i] = scanner.nextInt();
                    }
                    scanner.nextLine();
                    processArray(array);
                    break;

                case 0:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Некорректный выбор. Введите 0, 1 или 2.");
            }
        }
    }
}


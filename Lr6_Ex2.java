package Lr6;

import java.util.Scanner;

public class Lr6_Ex2 {
    private static int counter = 0;

    public static void showAndIncrement() {
        System.out.println("Текущее значение: " + counter);
        counter++;
    }

    public static void setCounter(int value) {
        counter = value;
        System.out.println("Значение счётчика установлено в: " + counter);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Программа-счётчик");
        System.out.println("Команды:");
        System.out.println("  1 - показать и увеличить значение");
        System.out.println("  2 - установить новое значение");
        System.out.println("  0 - выход");

        while (true) {
            System.out.print("\nВведите команду (0-2): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    showAndIncrement();
                    break;

                case 2:
                    System.out.print("Введите новое значение счётчика: ");
                    int newValue = scanner.nextInt();
                    scanner.nextLine();
                    setCounter(newValue);
                    break;

                case 0:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Некорректная команда. Введите 0, 1 или 2.");
            }
        }
    }
}

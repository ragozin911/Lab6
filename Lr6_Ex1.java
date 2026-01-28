package Lr6;

import java.util.Scanner;

public class Lr6_Ex1 {
    private char charField;
    private String textField;

    public void setValue(char c) {
        this.charField = c;
    }

    public void setValue(String s) {
        this.textField = s;
    }

    public void setValue(char[] chars) {
        if (chars == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }

        if (chars.length == 1) {
            this.charField = chars[0];
        } else {
            this.textField = new String(chars);
        }
    }

    public char getCharField() {
        return charField;
    }

    public String getTextField() {
        return textField;
    }

    public static void main(String[] args) {
        Lr6_Ex1 obj = new Lr6_Ex1();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Программа для работы с символьным и текстовым полями");
        System.out.println("Доступные команды:");
        System.out.println("  1 - задать символ");
        System.out.println("  2 - задать строку");
        System.out.println("  3 - задать массив символов");
        System.out.println("  4 - показать текущие значения");
        System.out.println("  0 - выход");

        while (true) {
            System.out.print("\nВведите команду (0-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите символ: ");
                    String input = scanner.nextLine();
                    if (input.length() == 1) {
                        obj.setValue(input.charAt(0));
                        System.out.println("Символ успешно установлен.");
                    } else {
                        System.out.println("Ошибка: нужно ввести ровно один символ!");
                    }
                    break;

                case 2:
                    System.out.print("Введите строку: ");
                    String text = scanner.nextLine();
                    obj.setValue(text);
                    System.out.println("Строка успешно установлена.");
                    break;

                case 3:
                    System.out.print("Введите последовательность символов (без пробелов): ");
                    String charsInput = scanner.nextLine();
                    if (!charsInput.isEmpty()) {
                        char[] charArray = charsInput.toCharArray();
                        obj.setValue(charArray);
                        System.out.println("Массив символов обработан.");
                    } else {
                        System.out.println("Ошибка: строка не должна быть пустой!");
                    }
                    break;

                case 4:
                    System.out.println("Текущие значения:");
                    System.out.println("Символьное поле: " + obj.getCharField());
                    System.out.println("Текстовое поле: " + obj.getTextField());
                    break;

                case 0:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Некорректная команда. Введите число от 0 до 4.");
            }
        }
    }
}

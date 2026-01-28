package Lr6;
import java.util.Scanner;
public class Lr6_Ex4 {

    public static long doubleFactorial(int n) {
        long result = 1;
        for (int i = n; i > 0; i -= 2) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число для вычисления двойного факториала: ");
        int n = scanner.nextInt();

        System.out.println(n + "!! = " + doubleFactorial(n));

        // Проверка для примера из задания
        System.out.println("Проверка: 6!! = " + doubleFactorial(6) + " (должно быть 48)");
        System.out.println("Проверка: 5!! = " + doubleFactorial(5) + " (должно быть 15)");

        scanner.close();
    }
}
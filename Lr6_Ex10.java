package Lr6;
import java.util.Scanner;
import java.util.Arrays;
public class Lr6_Ex10 {

    public static int[] findMinMax(int... numbers) {
        if (numbers.length == 0) {
            return new int[]{0, 0};
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        return new int[]{min, max};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];
        System.out.println("Введите " + n + " чисел:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        int[] result = findMinMax(numbers);
        System.out.println("Минимум и максимум: " + Arrays.toString(result));

        // Демонстрация работы с произвольным количеством аргументов
        int[] result2 = findMinMax(5, 10, 3, 8, 1);
        System.out.println("Пример с 5 аргументами [5,10,3,8,1]: " + Arrays.toString(result2));

        scanner.close();
    }
}
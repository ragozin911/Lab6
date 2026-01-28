package Lr6;
import java.util.Scanner;
public class Lr6_Ex8 {

    public static double arrayAverage(int[] array) {
        if (array.length == 0) return 0;

        int sum = 0;
        for (int num : array) {
            sum += num;
        }

        return (double) sum / array.length;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] array = new int[size];
        System.out.println("Введите " + size + " чисел:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }

        double average = arrayAverage(array);
        System.out.printf("Среднее значение: %.2f\n", average);

        scanner.close();
    }
}
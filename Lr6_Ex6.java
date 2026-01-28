package Lr6;
import java.util.Scanner;
import java.util.Arrays;
public class Lr6_Ex6 {

    public static int[] getFirstElements(int[] array, int count) {
        if (count >= array.length) {
            return Arrays.copyOf(array, array.length);
        }

        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = array[i];
        }
        return result;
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

        System.out.print("Сколько первых элементов взять? ");
        int count = scanner.nextInt();

        int[] result = getFirstElements(array, count);

        System.out.println("Исходный массив: " + Arrays.toString(array));
        System.out.println("Результирующий массив: " + Arrays.toString(result));

        scanner.close();
    }
}
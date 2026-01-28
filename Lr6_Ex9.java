package Lr6;
import java.util.Scanner;
import java.util.Arrays;
public class Lr6_Ex9 {

    public static void swapPairs(char[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            char temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество символов: ");
        int n = scanner.nextInt();

        char[] chars = new char[n];
        System.out.println("Введите " + n + " символов:");
        for (int i = 0; i < n; i++) {
            chars[i] = scanner.next().charAt(0);
        }

        System.out.println("Исходный массив: " + Arrays.toString(chars));
        swapPairs(chars);
        System.out.println("После обмена: " + Arrays.toString(chars));

        scanner.close();
    }
}
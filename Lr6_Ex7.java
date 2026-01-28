package Lr6;
import java.util.Scanner;
import java.util.Arrays;
public class Lr6_Ex7 {

    public static int[] charCodes(char[] chars) {
        int[] codes = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            codes[i] = (int) chars[i];
        }
        return codes;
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

        int[] codes = charCodes(chars);

        System.out.println("Символы: " + Arrays.toString(chars));
        System.out.println("Коды символов: " + Arrays.toString(codes));

        scanner.close();
    }
}
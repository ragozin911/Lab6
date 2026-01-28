package Lr6;
import java.util.Scanner;
public class Lr6_Ex5 {

    public static long sumOfSquares(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }
        return sum;
    }

    public static long sumOfSquaresFormula(int n) {
        return (long) n * (n + 1) * (2L * n + 1) / 6;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите n: ");
        int n = scanner.nextInt();

        long iterativeSum = sumOfSquares(n);
        long formulaSum = sumOfSquaresFormula(n);

        System.out.println("Сумма квадратов (итеративно): " + iterativeSum);
        System.out.println("Сумма квадратов (по формуле): " + formulaSum);
        System.out.println("Результаты совпадают: " + (iterativeSum == formulaSum));

        scanner.close();
    }
}
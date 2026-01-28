//Задача 1991
package Lr6;
import java.util.Scanner;

public class Lr6_Ex12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ситуация на поле боя");
        System.out.println("Введите количество блоков дроидов (n) и количество дроидов в блоке (k):");
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        System.out.println("Введите количество бум-бумов в каждой из " + n + " тележек:");
        int[] boomBooms = new int[n];
        for (int i = 0; i < n; i++) {
            boomBooms[i] = scanner.nextInt();
        }

        int unusedBoomBooms = 0;
        int survivingDroids = 0;

        System.out.println("\nРезультат");

        for (int i = 0; i < n; i++) {
            int boomBoomsInCart = boomBooms[i];
            int droidsInBlock = k;

            if (boomBoomsInCart >= droidsInBlock) {
                unusedBoomBooms += (boomBoomsInCart - droidsInBlock);
                System.out.println("Блок " + (i+1) + ": Уничтожено " + droidsInBlock + " дроидов, " +
                        (boomBoomsInCart - droidsInBlock) + " бум-бумов не использовано");
            } else {
                survivingDroids += (droidsInBlock - boomBoomsInCart);
                System.out.println("Блок " + (i+1) + ": Уничтожено " + boomBoomsInCart + " дроидов, " +
                        (droidsInBlock - boomBoomsInCart) + " дроидов выжило");
            }
        }

        System.out.println("\nИтог");
        System.out.println("Неиспользованных бум-бумов: " + unusedBoomBooms);
        System.out.println("Выживших дроидов: " + survivingDroids);

        scanner.close();
    }
}

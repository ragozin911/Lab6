//Задача 1607
package Lr6;
import java.util.Scanner;

public class Lr6_Ex11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Стартовая цена Пети: ");
        int a = scanner.nextInt();

        System.out.print("Надбавка Пети к своей цене: ");
        int b = scanner.nextInt();

        System.out.print("Стартовая цена таксиста: ");
        int c = scanner.nextInt();

        System.out.print("Скидка таксиста к своей цене: ");
        int d = scanner.nextInt();
        System.out.println("\nНачало торга");
        System.out.println("Петя начинает с цены: " + a + " руб.");
        System.out.println("Таксист начинает с цены: " + c + " руб.");
        System.out.println("Надбавка Пети: " + b + " руб.");
        System.out.println("Скидка таксиста: " + d + " руб.");

        int petyaPrice = a;
        int taxiPrice = c;
        int round = 1;

        while (petyaPrice < taxiPrice) {


            petyaPrice += b;
            System.out.println("Петя предлагает: " + petyaPrice + " руб.");

            if (petyaPrice >= taxiPrice) {
                System.out.println("Петя готов заплатить цену таксиста!");
                System.out.println("\nРезультат");
                System.out.println("Петя заплатит: " + taxiPrice + " руб.");
                break;
            }

            taxiPrice -= d;
            System.out.println("Таксист предлагает: " + taxiPrice + " руб.");

            if (taxiPrice <= petyaPrice) {
                System.out.println("Таксист согласен на цену Пети!");

                System.out.println("Петя заплатит: " + petyaPrice + " руб.");
                break;
            }

            round++;
        }

        if (a >= c) {
            System.out.println("\nРезультат");
            System.out.println("Цена Пети уже выше или равна цене таксиста!");
            System.out.println("Петя заплатит: " + a + " руб.");
        }

        scanner.close();
    }
}
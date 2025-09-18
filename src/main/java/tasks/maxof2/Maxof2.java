package tasks.maxof2;

import java.util.Scanner;

public class Maxof2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа сравнивает два числа и выводит наибольшее из них.");
        System.out.println("Введите первое число.");
        int a = scanner.nextInt();
        System.out.println("Введите второе число.");
        int b = scanner.nextInt();
        int result = a > b ? a : b;
        System.out.println("Наибольшее число: " + result);
    }
}
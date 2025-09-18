package tasks.sum;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа считает сумму двух чисел!");
        System.out.println("Введите первое число.");
        int a = scanner.nextInt();
        System.out.println("Введите второе число.");
        int b = scanner.nextInt();
        System.out.println("Результат сложения : " + (a + b));
    }
}

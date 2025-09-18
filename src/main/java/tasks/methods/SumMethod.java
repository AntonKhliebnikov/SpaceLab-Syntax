package tasks.methods;

import java.util.Scanner;

public class SumMethod {
    public int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        SumMethod sumMethod = new SumMethod();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа считает сумму двух чисел!");
        System.out.println("Введите первое число.");
        int a = scanner.nextInt();
        System.out.println("Введите второе число.");
        int b = scanner.nextInt();
        System.out.println("Результат сложения : " + sumMethod.sum(a, b));
    }
}

package tasks.sumrange;

import java.util.Scanner;

public class SumRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа считывает число и выводит сумму всех чисел от 1 до введенного числа.");
        System.out.println("Введите число.");
        int number = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i < number; i++) {
            sum += i;
        }
        System.out.println("Сумма всех чисел: " + sum);
    }
}
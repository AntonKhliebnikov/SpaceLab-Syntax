package tasks.multiplicationtable;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа считывает число и выводит таблицу умножения для этого числа от 1 до 10.");
        System.out.println("Введите число!");
        int number = scanner.nextInt();
        for (int i = 1; i < 11; i++) {
            System.out.print(number * i + " ");
        }
    }
}
package tasks.leapyear;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа проверяет, является ли введенный год високосным.");
        System.out.println("Введите год.");
        int year = scanner.nextInt();
        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        System.out.println(isLeap ? "Высокосный год!" : "Невысокосный год!");
    }
}

package tasks.signcheck;

import java.util.Scanner;

public class SignCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа проверяет, является ли введенное число положительным, отрицательным или нулем.");
        System.out.println("Введите число.");
        int number = scanner.nextInt();
        if (number > 0) {
            System.out.println("Вы ввели положительное число!");
        } else if (number < 0) {
            System.out.println("Вы ввели отрицательное число!");
        } else {
            System.out.println("Вы ввели нуль!");
        }

    }
}
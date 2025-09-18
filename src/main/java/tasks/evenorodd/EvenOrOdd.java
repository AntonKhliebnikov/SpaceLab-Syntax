package tasks.evenorodd;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа проверяет, является ли введенное число четным или нечетным, и выводит соответствующее сообщение.");
        System.out.println("Введите число.");
        int number = scanner.nextInt();
        System.out.println(number % 2 == 0 ? "Число четное!" : "Число нечетное!");
    }
}

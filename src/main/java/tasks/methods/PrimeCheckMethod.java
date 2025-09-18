package tasks.methods;

import java.util.Scanner;

public class PrimeCheckMethod {
    public boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        PrimeCheckMethod primeCheckMethod = new PrimeCheckMethod();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа проверяет, является ли введенное число простым (не имеет делителей, кроме 1 и самого себя), и возвращает соответствующее булево значение.");
        System.out.println("Введите число.");
        int number = scanner.nextInt();
        System.out.println(primeCheckMethod.isPrime(number));
    }
}
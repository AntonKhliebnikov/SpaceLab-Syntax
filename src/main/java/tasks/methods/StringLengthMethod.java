package tasks.methods;

import java.util.Scanner;

public class StringLengthMethod {
    public int stringLength(String str) {
        return str.length();
    }

    public static void main(String[] args) {
        StringLengthMethod stringLengthMethod = new StringLengthMethod();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Данная программа показывает длину строки.");
        System.out.println("Введите строку.");
        String str = scanner.nextLine();
        System.out.println("Длина строки: " + stringLengthMethod.stringLength(str));
    }
}

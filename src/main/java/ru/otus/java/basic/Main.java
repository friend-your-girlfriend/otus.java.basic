package ru.otus.java.basic;

import java.util.Scanner;

public class Main {
    static void main() {
        selectMethod();
    }

    public static void selectMethod() {
        do {
            int a = (int) (Math.random() * 30 + 1);
            int b = (int) (Math.random() * 30 + 1);
            int c = (int) (Math.random() * 30 + 1);

            printMenu();

            String input = new Scanner(System.in).nextLine();
            int number = Integer.parseInt(input);

            switch (number) {
                case 1:
                    greetings();
                    break;
                case 2:
                    checkSign(a, b, c);
                    break;
                case 3:
                    selectColor(a);
                    break;
                case 4:
                    compareNumbers(a, b);
                    break;
                case 5:
                    addOrSubtractAndPrint(a, b, true);
                    break;
                case 6:
                    addOrSubtractAndPrint(a, b, false);
                    break;
                case 0:
                    return;
            }
        } while (true);
    }

    public static void printMenu() {
        System.out.println("Меню:");
        System.out.println("1. Вызов метода greetings()");
        System.out.println("2. Вызов метода checkSign(a, b, c)");
        System.out.println("3. Вызов метода selectColor(a)");
        System.out.println("4. Вызов метода compareNumbers(a, b)");
        System.out.println("5. Вызов метода addOrSubtractAndPrint(a, b, true)");
        System.out.println("6. Вызов метода addOrSubtractAndPrint(a, b, false)");
        System.out.println("0. Выход");
    }

    public static void greetings() {
        System.out.println("Hello\nWorld\nfrom\nJava");
    }

    public static void checkSign(int a,int b, int c) {
        int sum = a + b + c;
        if (sum >= 0) {
            System.out.println("Сумма положительна");
        } else {
            System.out.println("Сумма отрицательна");
        }
    }

    public static void selectColor(int data) {
        if (data <= 10) {
            System.out.println("Красный");
        } else if (data > 10 && data <= 20) {
            System.out.println("Желтый");
        } else if (data > 20) {
            System.out.println("Зеленый");
        } else {
            System.out.println("Не поддерживается другой цвет");
        }
    }

    public static void compareNumbers(int a, int b) {
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static void addOrSubtractAndPrint(int initValue, int delta, boolean increment) {
        if (increment) {
            System.out.println("initValue + delta = " + (initValue + delta));
        } else {
            System.out.println("initValue - delta = " + (initValue - delta));
        }
    }
}

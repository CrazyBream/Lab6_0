package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Перший поліном ---");
        Polynomial p1 = createPolynomialFromInput(scanner);

        System.out.println("\n--- Другий поліном ---");
        Polynomial p2 = createPolynomialFromInput(scanner);

        MathOperation<Polynomial> multiplier = new PolynomialMultiplier();
        Polynomial result = multiplier.execute(p1, p2);

        System.out.println("\n==================================");
        System.out.println("Поліном 1: " + p1);
        System.out.println("Поліном 2: " + p2);
        System.out.println("Результат: " + result);
        System.out.println("==================================");
    }

    private static Polynomial createPolynomialFromInput(Scanner scanner) {
        System.out.print("Введіть ступінь полінома: ");
        int degree = scanner.nextInt();
        Polynomial poly = new Polynomial(degree);

        System.out.println("Введіть коефіцієнти (починаючи з найвищого ступеня):");
        for (int i = degree; i >= 0; i--) {
            System.out.print("Коефіцієнт для x^" + i + ": ");
            poly.setCoefficient(i, scanner.nextDouble());
        }
        return poly;
    }
}

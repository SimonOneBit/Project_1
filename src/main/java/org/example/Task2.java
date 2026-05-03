package org.example;


import java.util.Scanner;

public class Task2 {
        public static void main(String[] args) {
            final double ONE_DOLLER = 0.85;
            Scanner scanner = new Scanner(System.in);
            System.out.print("Введите сумму в долларах: ");
            double doller = scanner.nextDouble();
            double euro = doller * ONE_DOLLER;
            System.out.println("Евро: " + euro);
            scanner.close();
        }
}
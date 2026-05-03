package org.example;

import java.util.Scanner;


public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите радиус (см): ");
        double radius = scanner.nextDouble();
        double theAreaOfTheCricle = Math.PI * Math.pow(radius, 2);
        System.out.println("Площадь круга: " +theAreaOfTheCricle);
        scanner.close();
        }
    }
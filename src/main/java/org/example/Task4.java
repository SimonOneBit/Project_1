package org.example;

import java.util.Arrays;
import java.util.Random;

import static org.example.Task4.printArray;

public class Task4 {
    public static void main(String[] args) {

        final int MIN = 0;
        final int MAX = 10;

        int[][] array = new int[5][5];

        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                array[i][j] = random.nextInt(MIN, MAX);
            }
        }

        for (int i = 0; i < 5; i++) {
            Arrays.sort(array[i]);
        }

        System.out.println("Отсортированный массив:");
        printArray(array, 5, 5);

        System.out.println("\nЭлементы по диагонали:");
        for (int i = 0; i < 5; i++) {
            System.out.println("array[" + i + "][" + i + "] = " + array[i][i]);
        }
    }

    public static void printArray(int[][] array, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            System.out.print(" " + (i) + ": ");
            for (int j = 0; j < cols; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
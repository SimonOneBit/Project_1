package org.example;

import java.util.Arrays;
import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        final int NUMBER = 10;
        int[] numericData = new int[NUMBER];
        Random random = new Random();
        for (int i = 0; i < NUMBER; i++) {
            numericData[i] = random.nextInt(NUMBER);
        }
        int Max = numericData[0];
        for (int i = 0; i < NUMBER; i++) {
            if (numericData[i] > Max) {
                Max = numericData[i];
            }
        }
            System.out.println("Данные массива: " + Arrays.toString(numericData));
            System.out.println("Максимальное число: " +Max);
    }
}

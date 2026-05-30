package com.lab2.part3;

import com.lab2.Main;
import java.util.Scanner;

public class InputArrayAction {
    public void execute() {
        Scanner sc = Main.scanner;
        int[] arr = new int[35];
        System.out.println("\nВведите 35 целых чисел:");
        for (int i = 0; i < 35; i++) {
            System.out.printf("Элемент %d: ", i + 1);
            arr[i] = Main.readInt("");
        }
        Part3Menu.array = arr;

        System.out.println("\nВведённый массив:");
        new ArrayPI1D(arr).printArray();

        Main.dbManager.saveArray("original", new ArrayPI1D(arr).arrayToString());
        System.out.println("Массив сохранён в БД.");
    }
}
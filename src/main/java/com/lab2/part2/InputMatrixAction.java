package com.lab2.part2;

import com.lab2.Main;
import java.util.Scanner;

public class InputMatrixAction {
    public void execute() {
        Scanner sc = Main.scanner;
        Part2Menu.matrixA = inputMatrix(sc, "A");
        Part2Menu.matrixB = inputMatrix(sc, "B");

        System.out.println("\nМатрица A:");
        new ArrayPI(Part2Menu.matrixA).printMatrix();
        System.out.println("\nМатрица B:");
        new ArrayPI(Part2Menu.matrixB).printMatrix();

        Main.dbManager.saveMatrix("A", new ArrayPI(Part2Menu.matrixA).matrixToString());
        Main.dbManager.saveMatrix("B", new ArrayPI(Part2Menu.matrixB).matrixToString());
        System.out.println("Матрицы сохранены в БД.");
    }

    private int[][] inputMatrix(Scanner sc, String name) {
        System.out.println("\nВвод матрицы " + name + " (7x7):");
        int[][] matrix = new int[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.printf("Элемент [%d][%d]: ", i, j);
                matrix[i][j] = Main.readInt("");
            }
        }
        return matrix;
    }
}
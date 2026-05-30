package com.lab2.part2;

import com.lab2.Main;

public class MultiplyMatrixAction {
    public void execute() {
        if (Part2Menu.matrixA == null || Part2Menu.matrixB == null) {
            System.out.println("\nОшибка! Сначала введите матрицы (пункт 3).");
            return;
        }

        Matrix mA = new Matrix(Part2Menu.matrixA);
        Matrix mB = new Matrix(Part2Menu.matrixB);
        Matrix result = mA.multiply(mB);

        System.out.println("\nМатрица A x B (результат умножения):");
        result.printMatrix();

        Main.dbManager.saveMatrix("A_x_B", result.matrixToString());
        System.out.println("Результат сохранён в БД.");
    }
}
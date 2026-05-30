package com.lab2.part2;

import com.lab2.ExcelExporter;
import com.lab2.Main;

public class Part2Menu {
    public static int[][] matrixA = null;
    public static int[][] matrixB = null;

    public static void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║    ЧАСТЬ 2 - Матрицы (ООП)               ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Вывести все таблицы из PostgreSQL     ║");
            System.out.println("║ 2. Создать таблицу в PostgreSQL          ║");
            System.out.println("║ 3. Ввести две матрицы 7x7               ║");
            System.out.println("║ 4. Перемножить матрицы                   ║");
            System.out.println("║ 5. Сохранить данные в Excel              ║");
            System.out.println("║ 0. Назад в главное меню                  ║");
            System.out.println("╚══════════════════════════════════════════╝");

            int choice = Main.readInt("Выберите действие: ");
            switch (choice) {
                case 0 -> { return; }
                case 1 -> displayTables();
                case 2 -> Main.dbManager.createAllTables();
                case 3 -> new InputMatrixAction().execute();
                case 4 -> new MultiplyMatrixAction().execute();
                case 5 -> ExcelExporter.exportAndDisplay(Main.dbManager, "matrices");
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private static void displayTables() {
        System.out.println("\nТаблицы в БД:");
        for (String t : Main.dbManager.getAllTables()) {
            System.out.println(" - " + t);
        }
    }
}
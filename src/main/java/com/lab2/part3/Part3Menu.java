package com.lab2.part3;

import com.lab2.ExcelExporter;
import com.lab2.Main;

public class Part3Menu {
    public static int[] array = null;

    public static void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║   ЧАСТЬ 3 - Сортировка массива (ООП)     ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Вывести все таблицы из PostgreSQL     ║");
            System.out.println("║ 2. Создать таблицу в PostgreSQL          ║");
            System.out.println("║ 3. Ввести массив (35 элементов)          ║");
            System.out.println("║ 4. Отсортировать массив                  ║");
            System.out.println("║ 5. Сохранить данные в Excel              ║");
            System.out.println("║ 0. Назад в главное меню                  ║");
            System.out.println("╚══════════════════════════════════════════╝");

            int choice = Main.readInt("Выберите действие: ");
            switch (choice) {
                case 0 -> { return; }
                case 1 -> displayTables();
                case 2 -> Main.dbManager.createAllTables();
                case 3 -> new InputArrayAction().execute();
                case 4 -> new SortArrayAction().execute();
                case 5 -> ExcelExporter.exportAndDisplay(Main.dbManager, "arrays_1d");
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
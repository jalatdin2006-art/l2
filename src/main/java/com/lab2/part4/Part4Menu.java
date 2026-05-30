package com.lab2.part4;

import com.lab2.ExcelExporter;
import com.lab2.Main;

public class Part4Menu {
    public static void show() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║   ЧАСТЬ 4 - Student/Worker (ООП)         ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Вывести все таблицы из PostgreSQL     ║");
            System.out.println("║ 2. Создать таблицу в PostgreSQL          ║");
            System.out.println("║ 3. Ввести данные студента-работника      ║");
            System.out.println("║ 4. Сохранить всё и вывести в консоль     ║");
            System.out.println("║ 5. Сохранить данные в Excel              ║");
            System.out.println("║ 0. Назад в главное меню                  ║");
            System.out.println("╚══════════════════════════════════════════╝");

            int choice = Main.readInt("Выберите действие: ");
            switch (choice) {
                case 0 -> { return; }
                case 1 -> displayTables();
                case 2 -> Main.dbManager.createAllTables();
                case 3 -> new InputWorkerAction().execute();
                case 4 -> new InputWorkerAction().displayAll();
                case 5 -> ExcelExporter.exportAndDisplay(Main.dbManager, "workers");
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
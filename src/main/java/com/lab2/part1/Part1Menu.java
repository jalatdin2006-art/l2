package com.lab2.part1;

import com.lab2.ExcelExporter;
import com.lab2.Main;
import java.util.Scanner;

public class Part1Menu {
    private static String string1 = "";
    private static String string2 = "";

    public static void show() {
        Scanner sc = Main.scanner;
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║    ЧАСТЬ 1 - StringBuffer                ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Вывести все таблицы из PostgreSQL     ║");
            System.out.println("║ 2. Создать таблицу в PostgreSQL          ║");
            System.out.println("║ 3. Изменить порядок символов на обратный ║");
            System.out.println("║ 4. Добавить одну строку в другую         ║");
            System.out.println("║ 5. Сохранить данные в Excel              ║");
            System.out.println("║ 0. Назад в главное меню                  ║");
            System.out.println("╚══════════════════════════════════════════╝");

            int choice = Main.readInt("Выберите действие: ");
            switch (choice) {
                case 0 -> { return; }
                case 1 -> displayTables();
                case 2 -> Main.dbManager.createAllTables();
                case 3 -> new ReverseStringAction().execute(sc);
                case 4 -> new AppendStringAction().execute(sc);
                case 5 -> ExcelExporter.exportAndDisplay(Main.dbManager, "stringbuffer_ops");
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

    public static String getString1() { return string1; }
    public static void setString1(String s) { string1 = s; }
    public static String getString2() { return string2; }
    public static void setString2(String s) { string2 = s; }
}
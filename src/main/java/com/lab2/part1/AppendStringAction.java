package com.lab2.part1;

import com.lab2.Main;
import java.util.Scanner;

public class AppendStringAction {
    public void execute(Scanner sc) {
        String s1 = Part1Menu.getString1();
        String s2 = Part1Menu.getString2();

        if (s1.isEmpty() || s2.isEmpty()) {
            System.out.println("\nОшибка! Сначала выполните пункт 3 (ввод строк).");
            return;
        }

        // StringBuffer для добавления
        StringBuffer sb = new StringBuffer(s1);
        sb.append(s2);
        String result = sb.toString();

        System.out.println("\nСтрока 1: " + s1);
        System.out.println("Строка 2: " + s2);
        System.out.println("Результат добавления: " + result);

        Main.dbManager.saveStringBufferOp("добавление строк",
                "Стр1: " + s1 + ", Стр2: " + s2, "Результат: " + result);
        System.out.println("Результат сохранён в БД.");
    }
}
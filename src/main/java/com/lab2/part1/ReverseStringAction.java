package com.lab2.part1;

import com.lab2.Main;
import java.util.Scanner;

public class ReverseStringAction {
    public void execute(Scanner sc) {
        System.out.println("\nВведите первую строку (не менее 50 символов):");
        String s1 = sc.nextLine();
        while (s1.length() < 50) {
            System.out.println("Слишком короткая! Длина: " + s1.length() + ". Введите ещё раз:");
            s1 = sc.nextLine();
        }

        System.out.println("Введите вторую строку (не менее 50 символов):");
        String s2 = sc.nextLine();
        while (s2.length() < 50) {
            System.out.println("Слишком короткая! Длина: " + s2.length() + ". Введите ещё раз:");
            s2 = sc.nextLine();
        }

        Part1Menu.setString1(s1);
        Part1Menu.setString2(s2);

        // StringBuffer для реверса
        StringBuffer sb1 = new StringBuffer(s1);
        StringBuffer sb2 = new StringBuffer(s2);
        String reversed1 = sb1.reverse().toString();
        String reversed2 = sb2.reverse().toString();

        System.out.println("\nИсходная строка 1: " + s1);
        System.out.println("Обратная строка 1: " + reversed1);
        System.out.println("Исходная строка 2: " + s2);
        System.out.println("Обратная строка 2: " + reversed2);

        String result = "Строка1 обратная: " + reversed1 + "\nСтрока2 обратная: " + reversed2;
        Main.dbManager.saveStringBufferOp("реверс строк", "Стр1: " + s1 + ", Стр2: " + s2, result);
        System.out.println("Результат сохранён в БД.");
    }
}
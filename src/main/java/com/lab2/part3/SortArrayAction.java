package com.lab2.part3;

import com.lab2.Main;

public class SortArrayAction {
    public void execute() {
        if (Part3Menu.array == null) {
            System.out.println("\nОшибка! Сначала введите массив (пункт 3).");
            return;
        }

        Sort sorter = new Sort(Part3Menu.array);
        int[] ascending = sorter.sortAscending();
        int[] descending = sorter.sortDescending();

        System.out.println("\nПо возрастанию:");
        new ArrayPI1D(ascending).printArray();
        System.out.println("По убыванию:");
        new ArrayPI1D(descending).printArray();

        Main.dbManager.saveArray("ascending", new ArrayPI1D(ascending).arrayToString());
        Main.dbManager.saveArray("descending", new ArrayPI1D(descending).arrayToString());
        System.out.println("Результаты сохранены в БД.");
    }
}
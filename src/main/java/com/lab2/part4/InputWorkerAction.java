package com.lab2.part4;

import com.lab2.Main;
import java.util.Scanner;

public class InputWorkerAction {
    private static Worker worker = new Worker();

    public void execute() {
        Scanner sc = Main.scanner;
        System.out.print("\nВведите имя студента: ");
        worker.setName(sc.nextLine());
        System.out.print("Введите возраст: ");
        worker.setAge(Main.readInt(""));
        System.out.print("Введите зарплату: ");
        worker.setSalary(Double.parseDouble(sc.nextLine()));

        System.out.println("\nДанные сохранены в объекте Worker:");
        System.out.println(worker);

        Main.dbManager.saveWorker(worker.getName(), worker.getAge(), worker.getSalary());
        System.out.println("Данные сохранены в БД.");
    }

    public void displayAll() {
        if (worker.getName() == null) {
            System.out.println("\nОшибка! Сначала введите данные (пункт 3).");
            return;
        }
        System.out.println("\n=== Данные Worker ===");
        System.out.println(worker);
        System.out.println("(Данные в БД: таблица workers)");
    }
}
package com.lab2.part4;

public class Worker extends Student {
    private double salary;

    public void setSalary(double salary) { this.salary = salary; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Имя: " + getName() + ", Возраст: " + getAge() + ", Зарплата: " + getSalary();
    }
}
package com.lab2.part3;

public class ArrayPI1D {
    protected int[] array;

    public ArrayPI1D(int[] array) {
        this.array = array;
    }

    public void printArray() {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("%5d", array[i]);
            if ((i + 1) % 10 == 0) System.out.println();
        }
        System.out.println();
    }

    public String arrayToString() {
        StringBuilder sb = new StringBuilder();
        for (int val : array) {
            sb.append(val).append(" ");
        }
        return sb.toString();
    }
}
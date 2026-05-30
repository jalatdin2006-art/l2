package com.lab2.part2;

public class ArrayPI {
    protected int[][] matrix;

    public ArrayPI(int[][] matrix) {
        this.matrix = matrix;
    }

    public void printMatrix() {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%6d", val);
            }
            System.out.println();
        }
    }

    public String matrixToString() {
        StringBuilder sb = new StringBuilder();
        for (int[] row : matrix) {
            for (int val : row) {
                sb.append(val).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
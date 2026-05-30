package com.lab2.part2;

public final class Matrix extends ArrayPI {

    public Matrix(int[][] matrix) {
        super(matrix);
    }

    public Matrix multiply(Matrix other) {
        int rows = this.matrix.length;
        int cols = other.matrix[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < this.matrix[0].length; k++) {
                    result[i][j] += this.matrix[i][k] * other.matrix[k][j];
                }
            }
        }
        return new Matrix(result);
    }
}
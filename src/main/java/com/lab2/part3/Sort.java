package com.lab2.part3;

import java.util.Arrays;

public final class Sort extends ArrayPI1D {

    public Sort(int[] array) {
        super(array);
    }

    public int[] sortAscending() {
        int[] arr = Arrays.copyOf(array, array.length);
        bubbleSort(arr, true);
        return arr;
    }

    public int[] sortDescending() {
        int[] arr = Arrays.copyOf(array, array.length);
        bubbleSort(arr, false);
        return arr;
    }

    private void bubbleSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ascending) {
                    if (arr[j] > arr[j + 1]) swap(arr, j, j + 1);
                } else {
                    if (arr[j] < arr[j + 1]) swap(arr, j, j + 1);
                }
            }
        }
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
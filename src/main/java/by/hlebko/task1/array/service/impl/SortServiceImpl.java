package by.hlebko.task1.array.service.impl;

import by.hlebko.task1.array.service.SortService;
import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.exception.CustomArrayException;

public class SortServiceImpl implements SortService {

    @Override
    public void quickSort(CustomArray customArray) throws CustomArrayException {
        int[] array = customArray.getArray();
        if (array == null || array.length == 0) {
            return;
        }
        quickSort(array, 0, array.length - 1);
        customArray.setArray(array);
    }

    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    @Override
    public void bubleSort(CustomArray customArray) throws CustomArrayException {
        int[] array = customArray.getArray();
        if (array == null || array.length == 0) {
            return;
        }

        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    swap(array, j, j + 1);
                }
            }
        }
        customArray.setArray(array);
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}

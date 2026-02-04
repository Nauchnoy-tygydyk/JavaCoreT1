package by.hlebko.task1.array.service;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.exception.CustomArrayException;

public interface SortService {
    void quickSort(CustomArray customArray) throws CustomArrayException;
    void bubleSort(CustomArray customArray) throws CustomArrayException;
}

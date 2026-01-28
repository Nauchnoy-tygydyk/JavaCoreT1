package com.task.array.service;

import com.task.array.entity.CustomArray;
import com.task.array.exception.CustomArrayException;

public interface SortService {
    void quickSort(CustomArray customArray) throws CustomArrayException;
    void bubleSort(CustomArray customArray) throws CustomArrayException;
}

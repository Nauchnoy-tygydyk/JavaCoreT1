package com.task.array.service;

import com.task.array.entity.OperationsOfArray;
import com.task.array.entity.CustomArray;
import com.task.array.exception.CustomArrayException;

public interface ActionService {
    OperationsOfArray calculate(CustomArray customArray) throws CustomArrayException;
}

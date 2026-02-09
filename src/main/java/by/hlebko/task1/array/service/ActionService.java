package by.hlebko.task1.array.service;

import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.exception.CustomArrayException;

public interface ActionService {
    OperationsOfArray calculate(CustomArray customArray) throws CustomArrayException;
}

package by.hlebko.task1.array.service.impl;

import by.hlebko.task1.array.service.ActionService;
import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.exception.CustomArrayException;

public class ActionServiceImpl implements ActionService {

    @Override
    public OperationsOfArray calculate(CustomArray customArray) throws CustomArrayException {
        int[] array = customArray.getArray();


        //косяк
        if (array == null) {
            return new OperationsOfArray(0, 0, 0);
        }

        if (array.length == 0) {
            return new OperationsOfArray(0, 0, 0);
        }

        int max = array[0];
        int min = array[0];
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            int element = array[i];
            if (i == 0 || element > max) {
                max = element;
            }
            if (i == 0 || element < min) {
                min = element;
            }
            sum += element;
        }

        return new OperationsOfArray(max, min, sum);
    }
}

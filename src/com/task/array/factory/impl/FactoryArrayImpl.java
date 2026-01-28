package com.task.array.factory.impl;  // ✅ УБРАЛ java.

import com.task.array.factory.FactoryArray;
import com.task.array.entity.CustomArray;

public class FactoryArrayImpl implements FactoryArray {

    @Override
    public CustomArray createIntArray(int[] elements) {
        return CustomArray.createFromArray(elements);
    }
}
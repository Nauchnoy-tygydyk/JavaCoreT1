package by.hlebko.task1.array.factory.impl;

import by.hlebko.task1.array.factory.FactoryArray;
import by.hlebko.task1.array.entity.CustomArray;

import java.util.concurrent.atomic.AtomicLong;

public class FactoryArrayImpl implements FactoryArray {
    private static final AtomicLong idGenerator = new AtomicLong(System.currentTimeMillis());

    @Override
    public CustomArray createIntArray(int[] elements) {
        return CustomArray.createFromArray(idGenerator.incrementAndGet(), elements);
    }
}

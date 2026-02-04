package by.hlebko.task1.array.specification.impl;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.specification.Specification;
import by.hlebko.task1.array.warehouse.Warehouse;

public class SumSpecification implements Specification {
  private final int minSum;
  private final int maxSum;

  public SumSpecification(int minSum, int maxSum) {
    this.minSum = minSum;
    this.maxSum = maxSum;
  }

  @Override
  public boolean specify(CustomArray array) {
    int sum = Warehouse.getInstance().get(array.getId()).getSum();
    return sum >= minSum && sum <= maxSum;
  }
}
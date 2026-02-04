package by.hlebko.task1.array.specification.impl;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.specification.Specification;

public class LengthSpecification implements Specification {
  private final int length;

  public LengthSpecification(int length) {
    this.length = length;
  }

  @Override
  public boolean specify(CustomArray array) {
    return array.length() == length;
  }
}
package by.hlebko.task1.array.specification.impl;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.specification.Specification;

public class IdSpecification implements Specification {
  private final long targetId;

  public IdSpecification(long targetId) {
    this.targetId = targetId;
  }

  @Override
  public boolean specify(CustomArray array) {
    return array.getId() == targetId;
  }
}
package by.hlebko.task1.array.entity;


import java.util.Objects;

public class OperationsOfArray {
  private final int max;
  private final int min;
  private final int sum;

  public OperationsOfArray(int max, int min, int sum) {
    this.max = max;
    this.min = min;
    this.sum = sum;
  }

  public static OperationsOfArray create(int max, int min, int sum) {
    return new OperationsOfArray(max, min, sum);
  }

  public int getMin() {
    return min;
  }

  public int getMax() {
    return max;
  }

  public int getSum() {
    return sum;
  }

  @Override
  public int hashCode() {
    return Objects.hash(max, min, sum);
  }

  @Override
  public boolean equals(Object n) {
    if (this == n) {
      return true;
    }
    if (n == null || getClass() != n.getClass()) {
      return false;
    }
    OperationsOfArray that = (OperationsOfArray) n;
    return max == that.max && min == that.min && sum == that.sum;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder("CalculateArray{");
    sb.append("max = ").append(max).append(", min = ")
            .append(min).append(", sum = ").append(sum).append('}');
    return sb.toString();
  }
}


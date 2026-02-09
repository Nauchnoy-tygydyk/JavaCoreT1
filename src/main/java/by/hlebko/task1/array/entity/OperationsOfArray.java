package by.hlebko.task1.array.entity;

public class OperationsOfArray {
  private final int max;
  private final int min;
  private final int sum;

  public OperationsOfArray(int max, int min, int sum) {
    this.max = max;
    this.min = min;
    this.sum = sum;
  }

  public int getMax() { return max; }
  public int getMin() { return min; }
  public int getSum() { return sum; }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    OperationsOfArray that = (OperationsOfArray) o;
    return max == that.max && min == that.min && sum == that.sum;
  }

  @Override
  public int hashCode() {
    return max + min + sum;
  }
}
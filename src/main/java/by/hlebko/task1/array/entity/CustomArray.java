package by.hlebko.task1.array.entity;

import by.hlebko.task1.array.observer.Observer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CustomArray {
  private int[] array;
  private long id;
  private final List<Observer> observers = new ArrayList<>();

  private CustomArray(long id, int[] array) {
    this.id = id;
    this.array = (array != null) ? array.clone() : new int[0];
  }

  public static CustomArray createFromArray(long id, int[] array) {
    return new CustomArray(id, array);
  }

  public void setArray(int[] array) {
    this.array = (array != null) ? array.clone() : new int[0];
    notifyObservers();
  }

  public void attach(Observer observer) {
    observers.add(observer);
  }

  private void notifyObservers() {
    for (Observer observer : observers) {
      observer.update(this.id, this.array);
    }
  }

  public long getId() { return id; }
  public int[] getArray() { return array.clone(); }
  public int length() { return array.length; }


  public void setElement(int index, int value) {
    if (index >= 0 && index < array.length) {
      this.array[index] = value;
      notifyObservers();
    }
    else {
      System.err.println("Index out of bounds: " + index);
    }
  }

  @Override
  public String toString() {
    return "ID: " + id + Arrays.toString(array);
  }
}
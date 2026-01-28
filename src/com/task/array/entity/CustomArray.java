package com.task.array.entity;

import java.util.Arrays;

public class CustomArray {
  private int[] array;

    private CustomArray(int[] array) {
    if (array != null) {
      this.array = array.clone();
    } else {
      this.array = null;
    }
  }

  public static CustomArray createFromArray(int[] array) {
    return new CustomArray(array);
  }

  public int[] getArray() {
    if (array != null) {
      return array.clone();
    }
    return new int[0];
  }

  public void setArray(int[] array) {
    if (array != null) {
      this.array = array.clone();
    } else {
      this.array = null;
    }
  }

  public int length() {
    if (array != null) {
      return array.length;
    }
    return 0;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;

    CustomArray that = (CustomArray) obj;
    if (length() != that.length()) return false;

    for (int i = 0; i < length(); i++) {
      if (array[i] != that.array[i]) return false;
    }
    return true;
  }

  @Override
  public int hashCode(){
    return Arrays.hashCode(array);
  }

  @Override
  public String toString() {
    if (array == null) return "CustomArray{array=null}";

    StringBuilder sb = new StringBuilder("CustomArray{array=[");
    for (int i = 0; i < array.length; i++) {
      sb.append(array[i]);
      if (i < array.length - 1) sb.append(", ");
    }
    sb.append("]}");
    return sb.toString();
  }
}
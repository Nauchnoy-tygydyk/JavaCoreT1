package by.hlebko.task1.array.repository.impl;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.repository.Repository;
import by.hlebko.task1.array.specification.Specification;
import by.hlebko.task1.array.warehouse.Warehouse;

import java.util.*;

public class RepositoryImpl implements Repository {
  private static RepositoryImpl instance;
  private final Map<Long, CustomArray> storage = new HashMap<>();

  private RepositoryImpl() {}

  public static RepositoryImpl getInstance() {
    if (instance == null) {
      instance = new RepositoryImpl();
    }
    return instance;
  }
  public void clear() {
    storage.clear();
  }
  @Override
  public int size() {
    return storage.size();
  }

  @Override
  public void save(CustomArray array) {
    if (array != null) {
      array.attach(Warehouse.getInstance());
      Warehouse.getInstance().update(array.getId(), array.getArray());
      storage.put(array.getId(), array);
    }
  }

  @Override
  public void deleteById(long id) {
    storage.remove(id);
    Warehouse.getInstance().remove(id);
  }

  @Override
  public List<CustomArray> findAll() {
    return new ArrayList<>(storage.values());
  }

  @Override
  public CustomArray findById(long id) {
    return storage.get(id);
  }

  @Override
  public List<CustomArray> findByMin(int min) {
    List<CustomArray> result = new ArrayList<>();
    Warehouse warehouse = Warehouse.getInstance();
    for (CustomArray array : storage.values()) {
      OperationsOfArray stats = warehouse.get(array.getId());
      if (stats != null && stats.getMin() == min) {
        result.add(array);
      }
    }
    return result;
  }

  @Override
  public List<CustomArray> findByMax(int max) {
    List<CustomArray> result = new ArrayList<>();
    Warehouse warehouse = Warehouse.getInstance();
    for (CustomArray array : storage.values()) {
      OperationsOfArray stats = warehouse.get(array.getId());
      if (stats != null && stats.getMax() == max) {
        result.add(array);
      }
    }
    return result;
  }

  @Override
  public List<CustomArray> findByLength(int length) {
    List<CustomArray> result = new ArrayList<>();
    for (CustomArray array : storage.values()) {
      if (array.length() == length) {
        result.add(array);
      }
    }
    return result;
  }

  @Override
  public List<CustomArray> query(Specification specification) {
    List<CustomArray> result = new ArrayList<>();
    for (CustomArray array : storage.values()) {
      if (specification.specify(array)) {
        result.add(array);
      }
    }
    return result;
  }

  @Override
  public List<CustomArray> sort(Comparator<CustomArray> comparator) {
    List<CustomArray> list = new ArrayList<>(storage.values());
    list.sort(comparator);
    return list;
  }
}
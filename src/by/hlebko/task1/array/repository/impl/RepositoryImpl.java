package by.hlebko.task1.array.repository.impl;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.warehouse.Warehouse;
import by.hlebko.task1.array.repository.Repository;
import by.hlebko.task1.array.specification.Specification;

import java.util.*;
import java.util.stream.Collectors;

public class RepositoryImpl implements Repository {
  private static RepositoryImpl instance;
  private final Map<Long, CustomArray> storage = new HashMap<>();

  private RepositoryImpl() {
  }

  public static RepositoryImpl getInstance() {
    if (instance == null) {
      instance = new RepositoryImpl();
    }
    return instance;
  }

  @Override
  public int size() {
    return storage.size();
  }

  @Override
  public void save(CustomArray array) {
    if (array != null && array.getId() > 0) {
      array.attach(Warehouse.getInstance());
      Warehouse.getInstance().update(array.getId(), array.getArray());
      storage.put(array.getId(), array);
    }
  }

  @Override
  public List<CustomArray> findAll() {
    return new ArrayList<>(storage.values());
  }

  @Override
  public void deleteById(long id) {
    storage.remove(id);
  }

  @Override
  public CustomArray findById(long id) {
    return storage.get(id);
  }




  public List<CustomArray> sort(Comparator<CustomArray> comparator) {
    List<CustomArray> list = new ArrayList<>(storage.values());
    list.sort(comparator);
    return list;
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
}
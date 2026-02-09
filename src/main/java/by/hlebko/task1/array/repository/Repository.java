package by.hlebko.task1.array.repository;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.specification.Specification;
import java.util.Comparator;
import java.util.List;

public interface Repository {
  int size();
  void save(CustomArray array);
  void deleteById(long id);
  List<CustomArray> findAll();
  CustomArray findById(long id);

  List<CustomArray> findByMin(int min);
  List<CustomArray> findByMax(int max);
  List<CustomArray> findByLength(int length);

  List<CustomArray> query(Specification specification);

  List<CustomArray> sort(Comparator<CustomArray> comparator);
}
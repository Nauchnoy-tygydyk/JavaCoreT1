package by.hlebko.task1.array.repository;


import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.specification.Specification;
import java.util.List;

public interface Repository {
  int size();
  void save(CustomArray array);
  List<CustomArray> findAll();
  void deleteById(long id);
  CustomArray findById(long id);

  List<CustomArray> query(Specification specification);

}

package by.hlebko.task1.array.observer;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.repository.impl.RepositoryImpl;
import by.hlebko.task1.array.warehouse.Warehouse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ObserverTest {

  @Test
  void testAutomaticWarehouseUpdate() {
    Warehouse warehouse = Warehouse.getInstance();
    RepositoryImpl repo = RepositoryImpl.getInstance();

    long id = 123L;
    int[] initialData = {1, 2, 3};
    CustomArray array = CustomArray.createFromArray(id, initialData);

    repo.save(array);
    assertEquals(6, warehouse.get(id).getSum());

    array.setArray(new int[]{10, 10, 10});

    assertEquals(30, warehouse.get(id).getSum(), "Warehouse не обновился автоматически после setArray!");
  }

  @Test
  void testSingleElementChangeUpdate() throws Exception {
    Warehouse warehouse = Warehouse.getInstance();
    RepositoryImpl repo = RepositoryImpl.getInstance();

    long id = 456L;
    CustomArray array = CustomArray.createFromArray(id, new int[]{1, 1, 1}); // Сумма = 3
    repo.save(array);

    array.setElement(0, 10);

    assertEquals(12, warehouse.get(id).getSum(), "Warehouse не обновился после изменения одного элемента!");
  }
}
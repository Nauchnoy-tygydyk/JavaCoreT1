package by.hlebko.task1.array.repository;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.repository.impl.RepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RepositorySearchTest {
  private final RepositoryImpl repo = RepositoryImpl.getInstance();

  @BeforeEach
  void setUp() {
    repo.clear(); // Очищаем Singleton перед каждым тестом
    repo.save(CustomArray.createFromArray(1L, new int[]{10, 20, 30}));
    repo.save(CustomArray.createFromArray(2L, new int[]{5, 15}));
  }

  @ParameterizedTest
  @CsvSource({
          "10, 1",
          "5, 1",
          "0, 0"
  })
  void testFindByMin(int minValue, int expectedCount) {
    assertEquals(expectedCount, repo.findByMin(minValue).size());
  }

  @ParameterizedTest
  @CsvSource({
          "3, 1",
          "2, 1",
          "10, 0"
  })
  void testFindByLength(int length, int expectedCount) {
    assertEquals(expectedCount, repo.findByLength(length).size());
  }
}
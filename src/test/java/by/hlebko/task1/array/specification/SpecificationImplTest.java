package by.hlebko.task1.array.specification;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.repository.impl.RepositoryImpl;
import by.hlebko.task1.array.specification.impl.SumSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpecificationImplTest {

  @BeforeEach
  void setUp() {
    RepositoryImpl.getInstance().clear();
  }

  @ParameterizedTest(name = "Для minSum {0} ожидаем {1} массива")
  @MethodSource("provideSumData")
  void testSumSpecification(int minSum, int expectedCount) {
    RepositoryImpl repo = RepositoryImpl.getInstance();

    repo.save(CustomArray.createFromArray(System.nanoTime(), new int[]{5, 5}));

    List<CustomArray> result = repo.query(new SumSpecification(minSum, Integer.MAX_VALUE));
    assertEquals(expectedCount, result.size(), "Неверное количество найденных массивов для суммы " + minSum);
  }

  private static Stream<Arguments> provideSumData() {
    return Stream.of(
            Arguments.of(10, 1),
            Arguments.of(100, 0)
    );
  }
}
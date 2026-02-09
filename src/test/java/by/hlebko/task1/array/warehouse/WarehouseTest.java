package by.hlebko.task1.array.warehouse;

import by.hlebko.task1.array.entity.OperationsOfArray;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WarehouseTest {

  @ParameterizedTest
  @MethodSource("provideArraysForCalculation")
  void testUpdateLogic(int[] array, int expectedMax, int expectedMin, int expectedSum) {
    Warehouse warehouse = Warehouse.getInstance();
    long testId = 999L;

    warehouse.update(testId, array);
    OperationsOfArray stats = warehouse.get(testId);

    assertEquals(expectedMax, stats.getMax(), "Ошибка в MAX");
    assertEquals(expectedMin, stats.getMin(), "Ошибка в MIN");
    assertEquals(expectedSum, stats.getSum(), "Ошибка в SUM");
  }

  private static Stream<Arguments> provideArraysForCalculation() {
    return Stream.of(
            Arguments.of(new int[]{1, 2, 3}, 3, 1, 6),
            Arguments.of(new int[]{-10, 0, 10}, 10, -10, 0),
            Arguments.of(new int[]{5, 5, 5}, 5, 5, 15),
            Arguments.of(new int[]{-1, -2, -3}, -1, -3, -6)
    );
  }
}
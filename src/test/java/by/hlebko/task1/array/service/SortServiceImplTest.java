package by.hlebko.task1.array.service;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.service.impl.SortServiceImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class SortServiceImplTest {
  private final SortService sortService = new SortServiceImpl();

  @ParameterizedTest
  @MethodSource("provideArrays")
  void testQuickSort(int[] input, int[] expected) throws Exception {
    CustomArray array = CustomArray.createFromArray(1L, input);
    sortService.quickSort(array);
    assertArrayEquals(expected, array.getArray());
  }

  private static Stream<Arguments> provideArrays() {
    return Stream.of(
            Arguments.of(new int[]{3, 1, 2}, new int[]{1, 2, 3}),
            Arguments.of(new int[]{10, -5, 0}, new int[]{-5, 0, 10}),
            Arguments.of(new int[]{1, 1, 1}, new int[]{1, 1, 1})
    );
  }
}
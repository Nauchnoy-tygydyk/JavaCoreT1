package by.hlebko.task1.array.service;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.service.impl.ActionServiceImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class ActionServiceImplTest {
  private final ActionService service = new ActionServiceImpl();

  @ParameterizedTest
  @MethodSource("provideData")
  void testCalculate(int[] input, int max, int min, int sum) throws Exception {
    CustomArray array = CustomArray.createFromArray(1L, input);
    OperationsOfArray stats = service.calculate(array);
    assertEquals(max, stats.getMax());
    assertEquals(min, stats.getMin());
    assertEquals(sum, stats.getSum());
  }

  private static Stream<Arguments> provideData() {
    return Stream.of(
            Arguments.of(new int[]{1, 2, 3}, 3, 1, 6),
            Arguments.of(new int[]{-10, 0, 10}, 10, -10, 0),
            Arguments.of(new int[]{5, 5, 5}, 5, 5, 15)
    );
  }
}
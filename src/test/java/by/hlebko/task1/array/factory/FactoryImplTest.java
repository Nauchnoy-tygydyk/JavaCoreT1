package by.hlebko.task1.array.factory;

import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.factory.impl.FactoryArrayImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class FactoryImplTest {
  private final FactoryArray factory = new FactoryArrayImpl();

  @ParameterizedTest
  @MethodSource("provideArrays")
  void testCreateIntArray(int[] input) {
    CustomArray array1 = factory.createIntArray(input);
    CustomArray array2 = factory.createIntArray(input);

    assertNotNull(array1);
    assertArrayEquals(input, array1.getArray());
    assertNotEquals(array1.getId(), array2.getId(), "ID должны быть уникальными");
  }

  private static Stream<Arguments> provideArrays() {
    return Stream.of(
            Arguments.of(new int[]{1, 2, 3}),
            Arguments.of(new int[]{}),
            Arguments.of(new int[]{-5, 0, 5})
    );
  }
}
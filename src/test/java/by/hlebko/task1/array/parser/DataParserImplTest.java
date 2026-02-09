package by.hlebko.task1.array.parser;

import by.hlebko.task1.array.parser.impl.DataParserImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class DataParserImplTest {
  private final DataParser parser = new DataParserImpl();

  @ParameterizedTest
  @MethodSource("provideStringsForParsing")
  void testParse(String input, int[] expected) {
    int[] actual = parser.parse(input);
    assertArrayEquals(expected, actual, "Массивы должны совпадать");
  }

  private static Stream<Arguments> provideStringsForParsing() {
    return Stream.of(
            Arguments.of("1 2 3", new int[]{1, 2, 3}),
            Arguments.of("1, 2, 3", new int[]{1, 2, 3}),
            Arguments.of("1;2;3", new int[]{1, 2, 3}),
            Arguments.of("-5 -10", new int[]{-5, -10})
    );
  }
}
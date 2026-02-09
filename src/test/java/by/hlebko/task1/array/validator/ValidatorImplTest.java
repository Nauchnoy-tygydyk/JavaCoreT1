package by.hlebko.task1.array.validator;

import by.hlebko.task1.array.validator.impl.ValidatorImpl;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidatorImplTest {
  private final Validator validator = new ValidatorImpl();

  @ParameterizedTest
  @ValueSource(strings = {
          "1 2 3",
          "1, 2, 3",
          "1; 2; 3",
          "-1, -5, 10",
          "  100  "
  })
  void testIsValidPositive(String line) {
    assertTrue(validator.isValid(line), "Строка должна быть валидной: " + line);
  }

  @ParameterizedTest
  @ValueSource(strings = {
          "1 a 3",
          "",
          "   ",
          "1.2 3",
          "1/2/3"
  })
  void testIsValidNegative(String line) {
    assertFalse(validator.isValid(line), "Строка должна быть невалидной: " + line);
  }
}
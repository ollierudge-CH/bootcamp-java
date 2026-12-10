package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SquareRootComputationTests {

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "4, 2",
        "9, 3",
        "16, 4",
        "25, 5"
    })
    void testValidComputeSquareRoot(int input, double expected) {
        double result = SquareRootComputation.computeSquareRoot(input);
        assertEquals(expected, result, 0.000001);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -4, -9})
    void testInvalidComputeSquareRoot(int input) {
        assertThrows(IllegalArgumentException.class, () -> SquareRootComputation.computeSquareRoot(input));
    }

    @Test
    void testMaximumComputeSquareRoot() {
        double result = SquareRootComputation.computeSquareRoot(Integer.MAX_VALUE);
        assertEquals(Math.sqrt(Integer.MAX_VALUE), result, 0.000001);
    }

    @Test
    void testMinimumComputeSquareRoot() {
        assertThrows(IllegalArgumentException.class, () -> SquareRootComputation.computeSquareRoot(Integer.MIN_VALUE));
    }
}

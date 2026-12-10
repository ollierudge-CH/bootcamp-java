package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class EasterComputationTests {

    @ParameterizedTest( name = "Easter {2} is on {0}/{1}")
    @CsvSource({
            "16, 4, 2017",
            "22, 4, 1973",
            "9, 4, 2023",
            "26, 3, 1978",
            "21, 4, 2019",
            "12, 4, 1789",
            "1, 4, 2040",
            "31, 3, 1861"
    })
    public void testValidEasterComputation(int day, int month, int year) {
        int[] expected = new int[]{day, month, year};
        int[] actual = EasterComputation.computeEaster(year);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void testInvalidEasterComputation() {
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(1581));
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(3000));
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(0));
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(-2026));
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(Integer.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> EasterComputation.computeEaster(Integer.MAX_VALUE));
    }
}

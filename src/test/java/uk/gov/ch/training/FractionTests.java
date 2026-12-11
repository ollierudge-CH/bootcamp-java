package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FractionTests {
    Fraction fractionNumDen = new Fraction(2, 4);
    Fraction fractionNum = new Fraction(2);
    Fraction fractionNoParam = new Fraction();

    @Test
    void testDescribeForNumAndDen() {
        assertEquals("2/4", fractionNumDen.describe());
    }

    @Test
    void testDescribeForNum() {
        assertEquals("2/1", fractionNum.describe());
    }

    @Test
    void testDescribeForNoParam() {
        assertEquals("1/1", fractionNoParam.describe());
    }

    @Test
    void testToDoubleForNumAndDen() {
        assertEquals(0.5, fractionNumDen.toDouble());
    }

    @Test
    void testToDoubleForNum() {
        assertEquals(2.0, fractionNum.toDouble());
    }

    @Test
    void testToDoubleForNoParam() {
        assertEquals(1.0, fractionNoParam.toDouble());
    }

    @ParameterizedTest
    @CsvSource({
            "2, 4, 2",
            "6, 9, 3",
            "10, 15, 5",
            "3, 7, 1",
            "-6, 9, 3",
            "6, -9, 3",
            "-6, -9, 3",
            "0, 5, 5"
    })
    void testCalculateGCD(int num, int den, int expectedGCD) {
        Fraction fraction = new Fraction(num, den);
        int gcd = fraction.getGCD();

        assertEquals(expectedGCD, gcd);
    }

    @ParameterizedTest
    @CsvSource({
            "2, 4, 2/4",
            "-2, 4, -2/4",
            "2, -4, -2/4",
            "-2, -4, 2/4"
    })
    void testNumeratorHoldsSign(int num, int den, String expectedFraction) {
        Fraction fraction = new Fraction(num, den);

        assertEquals(expectedFraction, fraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "2, 4, 1/2",
            "6, 9, 2/3",
            "10, 15, 2/3",
            "3, 7, 3/7",
            "-6, 9, -2/3",
            "6, -9, -2/3",
            "-6, -9, 2/3"
    })
    void testReduceOnFraction(int num, int den, String expectedFraction) {
        Fraction fraction = new Fraction(num, den);
        Fraction reducedFraction = fraction.reduce();

        assertEquals(expectedFraction, reducedFraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "1 ,2, 1, 3, 5/6", // different dens
            "1, 4, 2, 4, 3/4", // same dens
            "-1, 2, -1, 3, -5/6" // negative
    })
    void testAddingFractions(int num1, int den1, int num2, int den2, String expectedFraction) {
        Fraction fraction1 = new Fraction(num1, den1);
        Fraction fraction2 = new Fraction(num2, den2);

        assertEquals(expectedFraction, fraction1.add(fraction2).describe());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 1, 3, 1/6", // different dens
            "3, 4, 1, 4, 1/2", // same dens
            "1, 2, 1, 2, 0/1", // subtracts to 0
            "-1, 2, 1, 2, -1/1", // negative result
            "1, 2, -1, 2, 1/1" // subtracting negative
    })
    void testSubtractingFractions(int num1, int den1, int num2, int den2, String expectedFraction) {
        Fraction fraction1 = new Fraction(num1, den1);
        Fraction fraction2 = new Fraction(num2, den2);

        assertEquals(expectedFraction, fraction1.subtract(fraction2).describe());
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 4, 5, 8/15", // normal multiply
            "1, 2, 2, 3, 1/3", // tests reduction
            "-2, 3, 4, 5, -8/15", // negative result
            "-2, 3, -4, 5, 8/15" // - * - = +
    })
    void testMultiplyingFractions(int num1, int den1, int num2, int den2, String expectedFraction) {
        Fraction fraction1 = new Fraction(num1, den1);
        Fraction fraction2 = new Fraction(num2, den2);

        assertEquals(expectedFraction, fraction1.multiply(fraction2).describe());
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 4, 5, 5/6", // normal division
            "1, 2, 1, 2, 1/1", // same fraction
            "2, 3, -4, 5, -5/6", // division by negative
            "-2, -3, -4, -5, 5/6", // both negative fractions
    })
    void testDividingFractions(int num1, int den1, int num2, int den2, String expectedFraction) {
        Fraction fraction1 = new Fraction(num1, den1);
        Fraction fraction2 = new Fraction(num2, den2);

        assertEquals(expectedFraction, fraction1.divide(fraction2).describe());
    }

    @Test
    void testDivisionByZero(){
        Fraction fraction1 = new Fraction(2, 3);
        Fraction fraction2 = new Fraction(0, 1);

        assertThrows(IllegalArgumentException.class, () -> fraction1.divide(fraction2));
    }
}

package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Learning tests for ExceptionsDemo (course 2.2)
// JUnit topics: assertDoesNotThrow, assertInstanceOf, assertThrows returns the exception for further checks
class ExceptionsLearningTests {

    @Test
    void parseReturnsTheNumberOrFallsBackToZero() {
        assertEquals(42, ExceptionsDemo.parse("42"));
        assertEquals(0, ExceptionsDemo.parse("forty-two")); // the NumberFormatException was caught inside
    }

    @Test
    void finallyRunsEvenAfterReturn() {
        List<String> log = new ArrayList<>();
        assertEquals("result", returnWithFinally(log));
        assertEquals(List.of("try", "finally"), log);
    }

    private static String returnWithFinally(List<String> log) {
        try {
            log.add("try");
            return "result";
        } finally {
            log.add("finally"); // runs after the return value is computed, before the method exits
        }
    }

    @Test
    void customExceptionCarriesExtraData() {
        assertDoesNotThrow(() -> ExceptionsDemo.requireAdult(18));
        InvalidAgeException e = assertThrows(InvalidAgeException.class, () -> ExceptionsDemo.requireAdult(15));
        assertEquals(15, e.getAge());
        assertEquals("Age 15 is below the minimum of 18", e.getMessage());
    }

    @Test
    void exceptionsFormAHierarchy() {
        InvalidAgeException e = new InvalidAgeException(15, 18);
        // An InvalidAgeException IS-A IllegalArgumentException IS-A RuntimeException, so it is unchecked
        assertInstanceOf(IllegalArgumentException.class, e);
        assertInstanceOf(RuntimeException.class, e);
    }

    @Test
    void assertThrowsAlsoAcceptsSubclasses() {
        // We ask for the parent type, and the more specific InvalidAgeException still matches
        assertThrows(IllegalArgumentException.class, () -> ExceptionsDemo.requireAdult(15));
        // assertThrowsExactly is stricter: the type must match exactly
        assertThrowsExactly(InvalidAgeException.class, () -> ExceptionsDemo.requireAdult(15));
    }

    @Test
    void badCastThrowsClassCastException() {
        Object o = "text";
        assertThrows(ClassCastException.class, () -> {
            Integer wrong = (Integer) o; // compiles, because o could be an Integer, but fails at run time
        });
    }
}


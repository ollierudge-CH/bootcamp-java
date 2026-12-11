package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreeterTests {
    Greeter greeter = new Greeter("Hello");


    @Test
    void testGreet() {

        assertEquals("Hello, World!", greeter.greet());
    }

    @Test
    void testGreetWithName() {
        assertEquals("Hello, Alice!", greeter.greet("Alice"));
    }

    @Test
    void testGreetWithBlank() {
        try {
            greeter.greet("");
            assert false; // Should not reach here
        } catch (IllegalArgumentException e) {
            assert e.getMessage().equals("Name must not be null or blank");
        }
    }

    @Test
    void testGreetWithNull() {
       try {
           greeter.greet(null);
           assert false; // Should not reach here
       } catch (IllegalArgumentException e) {
           assert e.getMessage().equals("Name must not be null or blank");
       }
   }

}

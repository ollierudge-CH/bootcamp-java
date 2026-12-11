package uk.gov.ch.training;

public class Greeter {
    private final String greeting;

    public Greeter(String greeting) {
        this.greeting = greeting;
    }

    public String greet(){
        return this.greet("World");
    }

    public String greet(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name must not be null or blank");
        }
        return greeting + ", " + name + "!";
    }


}

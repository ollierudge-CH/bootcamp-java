package uk.gov.ch.training;

public class SquareRootComputation {
    public static double computeSquareRoot(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if (number == 0 ){
            return 0;
        }
        double guess = 1;
        double previousGuess;
        double tolerance = 0.000001;

        do {
            previousGuess = guess;
            guess = (guess + number / guess) / 2;
        } while (Math.abs(guess - previousGuess) > tolerance);

        return guess;
    }
}

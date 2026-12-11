package uk.gov.ch.training;

public final class Fraction {
    private final int numerator;
    private final int denominator;
    private final int gcd;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        //Numerator holds the sign of the fraction
        if ( denominator < 0 ) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
        this.gcd = calculateGCD();
    }

    public Fraction(int numerator) {
        this.numerator = numerator;
        this.denominator = 1;
        this.gcd = calculateGCD();
    }

    public Fraction(){
        this.numerator = 1;
        this.denominator = 1;
        this.gcd = calculateGCD();
    }

    public String describe() {
        return numerator + "/" + denominator;
    }

    public double toDouble() {
        return (double) numerator / denominator;
    }

    public Fraction reduce() {
        int reducedNumerator = numerator / gcd;
        int reducedDenominator = denominator / gcd;
        return new Fraction(reducedNumerator, reducedDenominator);
    }

    public Fraction add(Fraction otherFraction) {
        int newNum = (this.numerator * otherFraction.denominator) + (otherFraction.numerator * this.denominator);
        int newDen = this.denominator * otherFraction.denominator;

        return new Fraction(newNum, newDen).reduce();
    }

    public Fraction subtract(Fraction otherFraction) {
        int newNum = (this.numerator * otherFraction.denominator) - (otherFraction.numerator * this.denominator);
        int newDen = this.denominator * otherFraction.denominator;

        return new Fraction(newNum, newDen).reduce();
    }

    public Fraction multiply(Fraction otherFraction) {
        int newNum = this.numerator * otherFraction.numerator;
        int newDen = this.denominator * otherFraction.denominator;

        return new Fraction(newNum, newDen).reduce();
    }

    public Fraction divide(Fraction otherFraction) {
        int newNum = this.numerator * otherFraction.denominator;
        int newDen = this.denominator * otherFraction.numerator;

        return new Fraction(newNum, newDen).reduce();
    }

    private int calculateGCD(){
        int a = Math.abs(numerator);
        int b = Math.abs(denominator);

        while(b != 0) {
            int remainder = b;
            b = a % b;
            a = remainder;
        }
        return a;
    }

    public int getGCD() {
        return this.gcd;
    }
}

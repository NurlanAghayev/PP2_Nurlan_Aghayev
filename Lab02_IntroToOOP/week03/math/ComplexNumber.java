package week03.math;

public class ComplexNumber {
    private final double real;
    private final double imag;

    public ComplexNumber(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public double re() { return real; }
    public double imag() { return imag; }

    public boolean equals(ComplexNumber other) {
        if (other == null) return false;
        return Math.abs(this.real - other.real) < 1e-9
            && Math.abs(this.imag - other.imag) < 1e-9;
    }

    public ComplexNumber conjugate() {
        return new ComplexNumber(real, -imag);
    }

    public ComplexNumber abs() {
        return new ComplexNumber(Math.hypot(real, imag), 0);
    }

    public ComplexNumber add(ComplexNumber other) {
        return new ComplexNumber(this.real + other.real, this.imag + other.imag);
    }

    public ComplexNumber sub(ComplexNumber other) {
        return new ComplexNumber(this.real - other.real, this.imag - other.imag);
    }

    public ComplexNumber mult(ComplexNumber other) {
        double r = this.real * other.real - this.imag * other.imag;
        double i = this.real * other.imag + this.imag * other.real;
        return new ComplexNumber(r, i);
    }

    public ComplexNumber pow(int n) {
        if (n < 0) throw new IllegalArgumentException("Exponent must be non-negative");
        ComplexNumber result = new ComplexNumber(1, 0);
        for (int i = 0; i < n; i++) {
            result = result.mult(this);
        }
        return result;
    }

    @Override
    public String toString() {
        if (imag >= 0) return real + " + " + imag + "i";
        return real + " - " + (-imag) + "i";
    }
}

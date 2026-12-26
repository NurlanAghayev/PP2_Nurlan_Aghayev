package week03.math;

public class ComplexTest {
    public static void main(String[] args) {
        ComplexNumber a = new ComplexNumber(3, 4);
        ComplexNumber b = new ComplexNumber(1, -2);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + a.add(b));
        System.out.println("a - b = " + a.sub(b));
        System.out.println("a * b = " + a.mult(b));
        System.out.println("conj(a) = " + a.conjugate());
        System.out.println("|a| = " + a.abs());
        System.out.println("a^3 = " + a.pow(3));
    }
}

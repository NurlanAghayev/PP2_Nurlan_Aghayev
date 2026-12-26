public class NumericFns<T extends Number> {
    private final T num;

    public NumericFns(T num) { this.num = num; }

    public double reciprocal() { return 1.0 / num.doubleValue(); }
    public double fractional() { return num.doubleValue() - num.intValue(); }

    public boolean absEqual(NumericFns<?> other) {
        return Math.abs(Math.abs(this.num.doubleValue()) - Math.abs(other.num.doubleValue())) < 1e-9;
    }

    public static void main(String[] args) {
        NumericFns<Double> d = new NumericFns<>(9.76);
        NumericFns<Float> f = new NumericFns<>(-9.76f);
        System.out.println("Reciprocal: " + d.reciprocal());
        System.out.printf("Fractional: %.2f%n", d.fractional());
        System.out.println("absEqual: " + new NumericFns<>(5.0).absEqual(new NumericFns<>(-5)));
    }
}

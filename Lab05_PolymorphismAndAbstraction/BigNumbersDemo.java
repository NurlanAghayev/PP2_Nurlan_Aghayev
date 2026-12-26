import java.math.BigDecimal;
import java.math.BigInteger;

public class BigNumbersDemo {
    public static BigInteger factorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) res = res.multiply(BigInteger.valueOf(i));
        return res;
    }

    public static void main(String[] args) {
        System.out.println("50! = " + factorial(50));
        System.out.println("2^100 = " + BigInteger.valueOf(2).pow(100));

        System.out.println("double: 2.35 - 1.95 = " + (2.35 - 1.95));
        System.out.println("BigDecimal: 2.35 - 1.95 = " + new BigDecimal("2.35").subtract(new BigDecimal("1.95")));

        float f = 1000000.0f + 1.2f - 1000000.0f;
        BigDecimal bd = new BigDecimal("1000000.0").add(new BigDecimal("1.2")).subtract(new BigDecimal("1000000.0"));
        System.out.println("float: 1000000.0f + 1.2f - 1000000.0f = " + f);
        System.out.println("BigDecimal: 1000000.0 + 1.2 - 1000000.0 = " + bd);
    }
}

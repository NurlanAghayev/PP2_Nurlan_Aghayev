package week03.datetime;

public class CustomDateTest {
    public static void main(String[] args) {
        CustomDate d1 = new CustomDate(2, 29, 2024);
        CustomDate d2 = new CustomDate(1, 12, 2020);
        d1.displayDate();
        d2.displayFormatted();
        System.out.println("Difference in days: " + d1.difference(d2));
        System.out.println("Compare(d2, d1): " + CustomDate.compare(d2, d1));
    }
}

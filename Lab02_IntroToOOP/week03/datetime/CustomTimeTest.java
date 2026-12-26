package week03.datetime;

public class CustomTimeTest {
    public static void main(String[] args) {
        CustomTime t0 = new CustomTime();
        CustomTime t1 = new CustomTime(9);
        CustomTime t2 = new CustomTime(14, 30);
        CustomTime t3 = new CustomTime(23, 5, 9);
        CustomTime copy = new CustomTime(t3);

        for (CustomTime t : new CustomTime[]{t0, t1, t2, t3, copy}) {
            System.out.println(t.toUniversalString() + " | " + t.toStandardString());
        }
    }
}

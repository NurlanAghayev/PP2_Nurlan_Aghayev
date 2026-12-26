public class RollingDie {
    public static void main(String[] args) {
        double r = Math.random();
        int face;
        if (r < 1.0 / 8) face = 1;
        else if (r < 2.0 / 8) face = 2;
        else if (r < 3.0 / 8) face = 3;
        else if (r < 4.0 / 8) face = 4;
        else if (r < 6.0 / 8) face = 5;
        else face = 6;

        System.out.println("Rolled: " + face);
    }
}

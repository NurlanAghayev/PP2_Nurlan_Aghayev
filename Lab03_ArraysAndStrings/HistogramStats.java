import java.util.Arrays;

public class HistogramStats {
    public static double[] computeStats(int[] grades) {
        int sum = 0;
        int[] hist = new int[11];
        for (int g : grades) {
            sum += g;
            hist[g]++;
        }
        double mean = (double) sum / grades.length;

        int[] sorted = grades.clone();
        Arrays.sort(sorted);
        double median;
        int n = sorted.length;
        if (n % 2 == 1) median = sorted[n / 2];
        else median = (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;

        int mode = 0;
        for (int i = 1; i < hist.length; i++) {
            if (hist[i] > hist[mode]) mode = i;
        }
        return new double[]{mean, median, mode};
    }

    public static void main(String[] args) {
        int[] grades = {7, 8, 10, 6, 7, 7, 5, 9, 8, 4, 7};
        int[] hist = new int[11];
        for (int g : grades) hist[g]++;

        System.out.println("Grade Histogram:");
        for (int i = 0; i <= 10; i++) {
            System.out.printf("%2d: %s%n", i, "*".repeat(hist[i]));
        }
        double[] stats = computeStats(grades);
        System.out.printf("Mean = %.2f, Median = %.2f, Mode = %.0f%n", stats[0], stats[1], stats[2]);
    }
}

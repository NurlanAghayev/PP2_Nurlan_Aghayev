import java.util.*;

public class GradesMapDemo {
    public static void main(String[] args) {
        Map<String, Double> grades = Map.of("Ali", 3.4, "Leyla", 3.9, "Nurlan", 3.9, "Sadi", 2.8);
        double maxGpa = Collections.max(grades.values());
        double avg = grades.values().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        long belowAvg = grades.values().stream().filter(g -> g < avg).count();

        System.out.print("Highest GPA (" + maxGpa + "): ");
        grades.forEach((k, v) -> { if (v == maxGpa) System.out.print(k + " "); });
        System.out.printf("%nAverage GPA: %.2f%nBelow average count: %d%n", avg, belowAvg);
    }
}

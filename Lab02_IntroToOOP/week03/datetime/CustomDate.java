package week03.datetime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CustomDate {
    private static final String[] MONTHS = {
        "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    private int month;
    private int day;
    private int year;

    public CustomDate(int month, int day, int year) {
        if (!isValid(month, day, year)) {
            throw new IllegalArgumentException("Invalid date: " + month + "/" + day + "/" + year);
        }
        this.month = month;
        this.day = day;
        this.year = year;
    }

    private static boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    private static int daysInMonth(int m, int y) {
        return switch (m) {
            case 2 -> isLeapYear(y) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    private static boolean isValid(int m, int d, int y) {
        return y >= 1 && m >= 1 && m <= 12 && d >= 1 && d <= daysInMonth(m, y);
    }

    public int getMonth() { return month; }
    public void setMonth(int month) {
        if (!isValid(month, day, year)) throw new IllegalArgumentException("Invalid month: " + month);
        this.month = month;
    }

    public int getDay() { return day; }
    public void setDay(int day) {
        if (!isValid(month, day, year)) throw new IllegalArgumentException("Invalid day: " + day);
        this.day = day;
    }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (!isValid(month, day, year)) throw new IllegalArgumentException("Invalid year: " + year);
        this.year = year;
    }

    public void displayDate() {
        System.out.println(month + "/" + day + "/" + year);
    }

    public void displayFormatted() {
        System.out.println(day + " " + MONTHS[month] + " " + year);
    }

    public long difference(CustomDate other) {
        LocalDate a = LocalDate.of(this.year, this.month, this.day);
        LocalDate b = LocalDate.of(other.year, other.month, other.day);
        return Math.abs(ChronoUnit.DAYS.between(a, b));
    }

    public static int compare(CustomDate d1, CustomDate d2) {
        if (d1.year != d2.year) return d1.year < d2.year ? 1 : -1;
        if (d1.month != d2.month) return d1.month < d2.month ? 1 : -1;
        if (d1.day != d2.day) return d1.day < d2.day ? 1 : -1;
        return 0;
    }
}

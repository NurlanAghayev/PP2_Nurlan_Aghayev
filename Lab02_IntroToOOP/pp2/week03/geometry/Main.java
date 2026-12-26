package pp2.week03.geometry;

public class Main {
    public static void main(String[] args) {
        Point a = new Point(0, 0);
        Point b = new Point(4, 4);
        Segment seg = new Segment(a, b);
        Point mid = new Point(2, 2);
        Point far = new Point(6, 6);

        System.out.println("Segment: " + seg + ", length = " + seg.length());
        System.out.println("Slope = " + seg.getSlope() + ", intercept = " + seg.getIntercept());
        System.out.println("mid on segment? " + seg.isOnSegment(mid));
        System.out.println("far on line? " + seg.isOnLine(far) + ", on segment? " + seg.isOnSegment(far));

        seg.translate(1, -1);
        System.out.println("After translate(1, -1): " + seg);
    }
}

import java.util.ArrayList;
import java.util.List;

class Point2D {
    float x, y;
    Point2D(float x, float y) { this.x = x; this.y = y; }
    float distance(Point2D other) {
        return (float) Math.hypot(this.x - other.x, this.y - other.y);
    }
    @Override
    public String toString() {
        return new StringBuilder("(").append(x).append(", ").append(y).append(")").toString();
    }
}

class Segment2D {
    Point2D p1, p2;
    Segment2D(Point2D p1, Point2D p2) { this.p1 = p1; this.p2 = p2; }
    float length() { return p1.distance(p2); }
    @Override
    public String toString() {
        return new StringBuilder("[").append(p1).append(", ").append(p2).append("]").toString();
    }
}

public class ObjectArraysDemo {
    public static Segment2D[] minLengthSegments(Segment2D[] segments) {
        float minLen = segments[0].length();
        for (Segment2D s : segments) minLen = Math.min(minLen, s.length());
        List<Segment2D> result = new ArrayList<>();
        for (Segment2D s : segments) {
            if (Math.abs(s.length() - minLen) < 1e-5f) result.add(s);
        }
        return result.toArray(new Segment2D[0]);
    }

    public static void main(String[] args) {
        Point2D[] pts = { new Point2D(0, 5), new Point2D(-3, 1), new Point2D(4, -2), new Point2D(1, 5) };
        float maxY = pts[0].y, minY = pts[0].y, minX = pts[0].x, maxX = pts[0].x;
        for (Point2D p : pts) {
            maxY = Math.max(maxY, p.y);
            minY = Math.min(minY, p.y);
            minX = Math.min(minX, p.x);
            maxX = Math.max(maxX, p.x);
        }
        System.out.print("Northernmost: "); for (Point2D p : pts) if (p.y == maxY) System.out.print(p + " ");
        System.out.print("\nSouthernmost: "); for (Point2D p : pts) if (p.y == minY) System.out.print(p + " ");
        System.out.print("\nWesternmost: ");  for (Point2D p : pts) if (p.x == minX) System.out.print(p + " ");
        System.out.print("\nEasternmost: ");  for (Point2D p : pts) if (p.x == maxX) System.out.print(p + " ");
        System.out.println();

        Segment2D[] segs = {
            new Segment2D(new Point2D(0, 0), new Point2D(3, 4)),
            new Segment2D(new Point2D(0, 0), new Point2D(1, 0)),
            new Segment2D(new Point2D(2, 2), new Point2D(2, 3))
        };
        System.out.print("Shortest segments: ");
        for (Segment2D s : minLengthSegments(segs)) System.out.print(s + " ");
        System.out.println();
    }
}

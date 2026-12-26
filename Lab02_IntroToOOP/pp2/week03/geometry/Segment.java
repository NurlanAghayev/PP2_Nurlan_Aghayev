package pp2.week03.geometry;

public class Segment {
    private static final float EPS = 1e-5f;
    private Point p1;
    private Point p2;

    public Segment(Point p1, Point p2) {
        this.p1 = new Point(p1);
        this.p2 = new Point(p2);
    }

    public Segment(float x1, float y1, float x2, float y2) {
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
    }

    public Point getP1() { return new Point(p1); }
    public void setP1(Point p) { this.p1 = new Point(p); }

    public Point getP2() { return new Point(p2); }
    public void setP2(Point p) { this.p2 = new Point(p); }

    public void translate(float dX, float dY) {
        p1.translate(dX, dY);
        p2.translate(dX, dY);
    }

    public float length() {
        return p1.distance(p2);
    }

    public boolean equals(Segment s) {
        if (s == null) return false;
        return (p1.equals(s.p1) && p2.equals(s.p2))
            || (p1.equals(s.p2) && p2.equals(s.p1));
    }

    public float getSlope() {
        float dx = p2.getX() - p1.getX();
        if (Math.abs(dx) < EPS) return Float.POSITIVE_INFINITY;
        return (p2.getY() - p1.getY()) / dx;
    }

    public float getIntercept() {
        float k = getSlope();
        if (Float.isInfinite(k)) return Float.NaN;
        return p1.getY() - k * p1.getX();
    }

    public boolean isOnLine(Point p) {
        float dx = p2.getX() - p1.getX();
        if (Math.abs(dx) < EPS) {
            return Math.abs(p.getX() - p1.getX()) < EPS;
        }
        float expectedY = getSlope() * p.getX() + getIntercept();
        return Math.abs(p.getY() - expectedY) < EPS;
    }

    public boolean isOnSegment(Point p) {
        if (!isOnLine(p)) return false;
        float minX = Math.min(p1.getX(), p2.getX()) - EPS;
        float maxX = Math.max(p1.getX(), p2.getX()) + EPS;
        float minY = Math.min(p1.getY(), p2.getY()) - EPS;
        float maxY = Math.max(p1.getY(), p2.getY()) + EPS;
        return p.getX() >= minX && p.getX() <= maxX
            && p.getY() >= minY && p.getY() <= maxY;
    }

    @Override
    public String toString() {
        return "[" + p1 + ", " + p2 + "]";
    }
}

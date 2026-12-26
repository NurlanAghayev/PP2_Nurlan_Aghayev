package pp2.week03.geometry;

public class Point {
    private float x;
    private float y;

    public Point() {
        this(0f, 0f);
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this(p.x, p.y);
    }

    public float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public void translate(float dX, float dY) {
        this.x += dX;
        this.y += dY;
    }

    public float distance(Point p) {
        float dx = this.x - p.x;
        float dy = this.y - p.y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    public boolean equals(Point p) {
        if (p == null) return false;
        return Math.abs(this.x - p.x) < 1e-5f && Math.abs(this.y - p.y) < 1e-5f;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

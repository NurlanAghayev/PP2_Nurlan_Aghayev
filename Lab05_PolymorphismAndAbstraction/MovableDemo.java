interface Movable {
    void moveUp();
    void moveDown();
    void moveLeft();
    void moveRight();
}

class MovablePoint implements Movable, Cloneable {
    int x, y;
    MovablePoint(int x, int y) { this.x = x; this.y = y; }
    public void moveUp() { y++; }
    public void moveDown() { y--; }
    public void moveLeft() { x--; }
    public void moveRight() { x++; }
    @Override public MovablePoint clone() {
        try { return (MovablePoint) super.clone(); }
        catch (CloneNotSupportedException e) { throw new AssertionError(e); }
    }
    @Override public String toString() { return "(" + x + ", " + y + ")"; }
}

class MovableSegment implements Movable, Cloneable {
    MovablePoint p1, p2;
    MovableSegment(MovablePoint p1, MovablePoint p2) { this.p1 = p1; this.p2 = p2; }
    public void moveUp() { p1.moveUp(); p2.moveUp(); }
    public void moveDown() { p1.moveDown(); p2.moveDown(); }
    public void moveLeft() { p1.moveLeft(); p2.moveLeft(); }
    public void moveRight() { p1.moveRight(); p2.moveRight(); }
    @Override public MovableSegment clone() {
        return new MovableSegment(p1.clone(), p2.clone()); // deep copy
    }
    @Override public String toString() { return "[" + p1 + ", " + p2 + "]"; }
}

class MovableCircle implements Movable {
    MovablePoint center;
    int radius;
    MovableCircle(MovablePoint center, int radius) { this.center = center; this.radius = radius; }
    public void moveUp() { center.moveUp(); }
    public void moveDown() { center.moveDown(); }
    public void moveLeft() { center.moveLeft(); }
    public void moveRight() { center.moveRight(); }
    @Override public String toString() { return "Circle(center=" + center + ", r=" + radius + ")"; }
}

public class MovableDemo {
    public static void moveAllRight(Movable[] items) {
        for (Movable m : items) m.moveRight();
    }

    public static void main(String[] args) {
        Movable[] items = {
            new MovablePoint(0, 0),
            new MovableSegment(new MovablePoint(1, 1), new MovablePoint(3, 3)),
            new MovableCircle(new MovablePoint(5, 5), 2)
        };
        moveAllRight(items);
        for (Movable m : items) System.out.println(m);
    }
}

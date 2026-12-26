class Rect {
    protected double width, height;

    public Rect(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rect r)) return false;
        return Double.compare(width, r.width) == 0 && Double.compare(height, r.height) == 0;
    }

    @Override
    public String toString() {
        return "Rectangle(" + width + " x " + height + ")";
    }
}

class Sq extends Rect {
    public Sq(double side) {
        super(side, side);
    }

    @Override
    public String toString() {
        return "Square(side=" + width + ")";
    }
}

public class ShapeHierarchyDemo {
    public static void main(String[] args) {
        Rect r1 = new Rect(5, 5);
        Rect r2 = new Rect(4, 6);
        Sq s1 = new Sq(5);
        System.out.println("r1.equals(r2): " + r1.equals(r2));
        System.out.println("r1.equals(s1): " + r1.equals(s1));
        System.out.println(s1);
    }
}

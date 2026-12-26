interface Resizable {
    void resize(double factor);
}

class ResizableCircle implements Resizable {
    double radius;
    ResizableCircle(double radius) { this.radius = radius; }
    @Override public void resize(double factor) { radius *= factor; }
    @Override public String toString() { return "Circle(r=" + radius + ")"; }
}

class ResizableRectangle implements Resizable {
    double width, height;
    ResizableRectangle(double width, double height) { this.width = width; this.height = height; }
    @Override public void resize(double factor) { width *= factor; height *= factor; }
    @Override public String toString() { return "Rectangle(" + width + " x " + height + ")"; }
}

class ResizableSquare extends ResizableRectangle {
    ResizableSquare(double side) { super(side, side); }
    @Override public String toString() { return "Square(side=" + width + ")"; }
}

public class ResizableDemo {
    public static void main(String[] args) {
        Resizable[] shapes = {
            new ResizableCircle(4),
            new ResizableRectangle(2, 5),
            new ResizableSquare(3)
        };
        for (Resizable s : shapes) {
            s.resize(1.5);
            System.out.println(s);
        }
    }
}

public class Triangle implements IShape {
    private Point a;
    private Point b;
    private Point c;

    public Triangle() {
        this.a = new Point(0, 0);
        this.b = new Point(0, 0);
        this.c = new Point(0, 0);
    }

    public Triangle(Point a, Point b, Point c) {
        this.a = new Point(a.getX(), a.getY());
        this.b = new Point(b.getX(), b.getY());
        this.c = new Point(c.getX(), c.getY());
    }

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        this.a = new Point(x1, y1);
        this.b = new Point(x2, y2);
        this.c = new Point(x3, y3);
    }

    public Point getA() { return a; }
    public void setA(Point a) { this.a = a; }
    public Point getB() { return b; }
    public void setB(Point b) { this.b = b; }
    public Point getC() { return c; }
    public void setC(Point c) { this.c = c; }

    public double sideAB() { return a.distanceTo(b); }
    public double sideBC() { return b.distanceTo(c); }
    public double sideCA() { return c.distanceTo(a); }

    @Override
    public double calculatePerimeter() {
        return sideAB() + sideBC() + sideCA();
    }

    @Override
    public double calculateArea() {
        double ab = sideAB();
        double bc = sideBC();
        double ca = sideCA();
        double p = (ab + bc + ca) / 2;
        return Math.sqrt(p * (p - ab) * (p - bc) * (p - ca));
    }

    @Override
    public double calculateDistance(Point p) {
        // Khoang cach tu diem p den trong tam
        Point center = getCenter();
        return center.distanceTo(p);
    }

    @Override
    public void move(double dx, double dy) {

    }

    @Override
    public void rotate(double angle) {

    }

    @Override
    public void zoom(double ratio) {

    }


    @Override
    public Point getCenter() {
        // Trong tam tam giac
        double cx = (a.getX() + b.getX() + c.getX()) / 3;
        double cy = (a.getY() + b.getY() + c.getY()) / 3;
        return new Point(cx, cy);
    }

    @Override
    public String toString() {
        return String.format("Triangle[A=%s, B=%s, C=%s, S=%.2f, C=%.2f]",
                a, b, c, calculateArea(), calculatePerimeter());
    }
}

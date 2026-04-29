public class Circle implements IShape {
    private Point center;
    private double radius;

    // Constructors
    public Circle() {
        this.center = new Point(0, 0);
        this.radius = 0;
    }

    public Circle(double radius) {
        this.center = new Point(0, 0);
        this.radius = radius;
    }

    public Circle(Point center, double radius) {
        this.center = new Point(center.getX(), center.getY());
        this.radius = radius;
    }

    public Circle(double cx, double cy, double radius) {
        this.center = new Point(cx, cy);
        this.radius = radius;
    }

    // Getters and Setters
    public Point getCenterPoint() {
        return center;
    }

    public void setCenterPoint(Point center) {
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // === IShape methods ===
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double calculateDistance(Point p) {
        // Khoang cach tu diem p den tam hinh tron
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
        return null;
    }


    @Override
    public String toString() {
        return String.format("Circle[tam=%s, r=%.2f, S=%.2f, C=%.2f]",
                center, radius, calculateArea(), calculatePerimeter());
    }
}

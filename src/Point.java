public class Point implements IShape {
    private double x;
    private double y;

    // Constructors
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Getters and Setters
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Tinh khoang cach giua 2 diem
    public double distanceTo(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // === IShape methods ===
    @Override
    public double calculateArea() {
        return 0; // Diem khong co dien tich
    }

    @Override
    public double calculatePerimeter() {
        return 0; // Diem khong co chu vi
    }

    @Override
    public double calculateDistance(Point p) {
        return distanceTo(p);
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
        return String.format("Point(%.2f, %.2f)", x, y);
    }
}

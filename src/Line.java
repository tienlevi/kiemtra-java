public class Line implements IShape {
    private Point p1;
    private Point p2;

    public Line() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(0, 0);
    }

    public Line(Point p1, Point p2) {
        this.p1 = new Point(p1.getX(), p1.getY());
        this.p2 = new Point(p2.getX(), p2.getY());
    }

    public Line(double x1, double y1, double x2, double y2) {
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
    }

    public Point getP1() {
        return p1;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    public double length() {
        return p1.distanceTo(p2);
    }

    @Override
    public double calculateArea() {
        return 0; 
    }

    @Override
    public double calculatePerimeter() {
        return length(); 
    }

    @Override
    public double calculateDistance(Point p) {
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
        return null;
    }


    @Override
    public String toString() {
        return String.format("Line[%s -> %s, do dai=%.2f]", p1, p2, length());
    }

   
    static void rotatePointAroundCenter(Point p, Point center, double radians) {
        double dx = p.getX() - center.getX();
        double dy = p.getY() - center.getY();
        double newX = center.getX() + dx * Math.cos(radians) - dy * Math.sin(radians);
        double newY = center.getY() + dx * Math.sin(radians) + dy * Math.cos(radians);
        p.setX(newX);
        p.setY(newY);
    }

    // Phong to / thu nho 1 diem tu tam
    static void zoomPointFromCenter(Point p, Point center, double ratio) {
        double newX = center.getX() + (p.getX() - center.getX()) * ratio;
        double newY = center.getY() + (p.getY() - center.getY()) * ratio;
        p.setX(newX);
        p.setY(newY);
    }
}

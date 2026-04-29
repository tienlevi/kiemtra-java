public class Rectangle implements IShape {
    // Luu 4 dinh de co the xoay
    private Point topLeft;
    private Point topRight;
    private Point bottomRight;
    private Point bottomLeft;

    // Constructors
    public Rectangle() {
        this.topLeft = new Point(0, 0);
        this.topRight = new Point(0, 0);
        this.bottomRight = new Point(0, 0);
        this.bottomLeft = new Point(0, 0);
    }

    // Tao hinh chu nhat tu chieu dai va chieu rong (dat tai goc toa do)
    public Rectangle(double width, double height) {
        this.topLeft = new Point(0, height);
        this.topRight = new Point(width, height);
        this.bottomRight = new Point(width, 0);
        this.bottomLeft = new Point(0, 0);
    }

    // Tao hinh chu nhat tu diem goc, chieu dai va chieu rong
    public Rectangle(Point origin, double width, double height) {
        double x = origin.getX();
        double y = origin.getY();
        this.bottomLeft = new Point(x, y);
        this.bottomRight = new Point(x + width, y);
        this.topRight = new Point(x + width, y + height);
        this.topLeft = new Point(x, y + height);
    }

    // Tao hinh chu nhat tu 4 dinh
    public Rectangle(Point topLeft, Point topRight, Point bottomRight, Point bottomLeft) {
        this.topLeft = new Point(topLeft.getX(), topLeft.getY());
        this.topRight = new Point(topRight.getX(), topRight.getY());
        this.bottomRight = new Point(bottomRight.getX(), bottomRight.getY());
        this.bottomLeft = new Point(bottomLeft.getX(), bottomLeft.getY());
    }

    // Getters and Setters
    public Point getTopLeft() { return topLeft; }
    public void setTopLeft(Point p) { this.topLeft = p; }
    public Point getTopRight() { return topRight; }
    public void setTopRight(Point p) { this.topRight = p; }
    public Point getBottomRight() { return bottomRight; }
    public void setBottomRight(Point p) { this.bottomRight = p; }
    public Point getBottomLeft() { return bottomLeft; }
    public void setBottomLeft(Point p) { this.bottomLeft = p; }

    // Tinh chieu dai va chieu rong
    public double getWidth() {
        return topLeft.distanceTo(topRight);
    }

    public double getHeight() {
        return topLeft.distanceTo(bottomLeft);
    }

    // === IShape methods ===
    @Override
    public double calculateArea() {
        return getWidth() * getHeight();
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (getWidth() + getHeight());
    }

    @Override
    public double calculateDistance(Point p) {
        // Khoang cach tu diem p den tam hinh chu nhat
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
        return String.format("Rectangle[TL=%s, TR=%s, BR=%s, BL=%s, S=%.2f, C=%.2f]",
                topLeft, topRight, bottomRight, bottomLeft, calculateArea(), calculatePerimeter());
    }
}

public interface IShape {
    // Nhom tinh toan
    double calculateArea();
    double calculatePerimeter();
    double calculateDistance(Point p);

    // Nhom bien doi
    void move(double dx, double dy);
    void rotate(double angle); // xoay quanh tam (do)
    void zoom(double ratio);   // phong to / thu nho theo ti le

    // Xac dinh tam cua hinh
    Point getCenter();

    // Hien thi thong tin
    String toString();
}

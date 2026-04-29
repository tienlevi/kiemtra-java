public interface IShape {
    // Nhom tinh toan
    double calculateArea();
    double calculatePerimeter();
    double calculateDistance(Point p);


    // Xac dinh tam cua hinh
    Point getCenter();

    // Hien thi thong tin
    String toString();
}

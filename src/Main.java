import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<IShape> shapes = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n========== QUAN LY HINH - PAINT APP ==========");
            System.out.println("1. Tao hinh ngau nhien va dua vao danh sach");
            System.out.println("2. Nhap hinh tu ban phim");
            System.out.println("3. Hien thi danh sach cac hinh");
            System.out.println("4. Tinh tong chu vi / dien tich");
            System.out.println("5. Tim hinh co dien tich lon nhat / nho nhat");
            System.out.println("6. Tinh khoang cach cac hinh den mot diem");
            System.out.println("0. Thoat");
            System.out.print("Lua chon cua ban: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    taoHinhNgauNhien(shapes, scanner);
                    break;
                case 2:
                    nhapHinhTuBanPhim(shapes, scanner);
                    break;
                case 3:
                    hienThiDanhSach(shapes);
                    break;
                case 4:
                    tinhTongChuViDienTich(shapes);
                    break;
                case 5:
                    timDienTichLonNhatNhoNhat(shapes);
                    break;
                case 6:
                    tinhKhoangCachDenDiem(shapes, scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }

        scanner.close();
    }

    private static void taoHinhNgauNhien(List<IShape> shapes, Scanner scanner) {
        System.out.print("Nhap so luong hinh muon tao ngau nhien: ");
        int n = scanner.nextInt();
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            int type = rand.nextInt(5); 
            IShape shape = null;

            switch (type) {
                case 0: // Point
                    shape = new Point(
                            rand.nextDouble() * 20 - 10,
                            rand.nextDouble() * 20 - 10
                    );
                    break;
                case 1: // Circle
                    shape = new Circle(
                            new Point(rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10),
                            rand.nextDouble() * 10 + 1
                    );
                    break;
                case 2: // Line
                    shape = new Line(
                            new Point(rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10),
                            new Point(rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10)
                    );
                    break;
                case 3: // Triangle
                    shape = new Triangle(
                            rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10,
                            rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10,
                            rand.nextDouble() * 20 - 10, rand.nextDouble() * 20 - 10
                    );
                    break;
                case 4: // Rectangle
                    shape = new Rectangle(
                            new Point(rand.nextDouble() * 10, rand.nextDouble() * 10),
                            rand.nextDouble() * 10 + 1,
                            rand.nextDouble() * 10 + 1
                    );
                    break;
            }

            if (shape != null) {
                shapes.add(shape);
                System.out.println("  Da tao: " + shape);
            }
        }
        System.out.println("=> Tong so hinh hien tai: " + shapes.size());
    }

    private static void nhapHinhTuBanPhim(List<IShape> shapes, Scanner scanner) {
        System.out.println("\nChon loai hinh muon nhap:");
        System.out.println("1. Point (Diem)");
        System.out.println("2. Circle (Hinh tron)");
        System.out.println("3. Line (Doan thang)");
        System.out.println("4. Triangle (Tam giac)");
        System.out.println("5. Rectangle (Hinh chu nhat)");
        System.out.print("Lua chon: ");
        int type = scanner.nextInt();

        IShape shape = null;

        switch (type) {
            case 1: // Point
                System.out.print("Nhap x: ");
                double px = scanner.nextDouble();
                System.out.print("Nhap y: ");
                double py = scanner.nextDouble();
                shape = new Point(px, py);
                break;

            case 2: // Circle
                System.out.print("Nhap toa do tam x: ");
                double cx = scanner.nextDouble();
                System.out.print("Nhap toa do tam y: ");
                double cy = scanner.nextDouble();
                System.out.print("Nhap ban kinh: ");
                double r = scanner.nextDouble();
                shape = new Circle(cx, cy, r);
                break;

            case 3: // Line
                System.out.print("Nhap x1: ");
                double lx1 = scanner.nextDouble();
                System.out.print("Nhap y1: ");
                double ly1 = scanner.nextDouble();
                System.out.print("Nhap x2: ");
                double lx2 = scanner.nextDouble();
                System.out.print("Nhap y2: ");
                double ly2 = scanner.nextDouble();
                shape = new Line(lx1, ly1, lx2, ly2);
                break;

            case 4: // Triangle
                System.out.println("Nhap toa do 3 dinh:");
                System.out.print("  A - x: ");
                double ax = scanner.nextDouble();
                System.out.print("  A - y: ");
                double ay = scanner.nextDouble();
                System.out.print("  B - x: ");
                double bx = scanner.nextDouble();
                System.out.print("  B - y: ");
                double by = scanner.nextDouble();
                System.out.print("  C - x: ");
                double cxx = scanner.nextDouble();
                System.out.print("  C - y: ");
                double cyy = scanner.nextDouble();
                shape = new Triangle(ax, ay, bx, by, cxx, cyy);
                break;

            case 5: // Rectangle
                System.out.print("Nhap toa do goc duoi trai x: ");
                double rx = scanner.nextDouble();
                System.out.print("Nhap toa do goc duoi trai y: ");
                double ry = scanner.nextDouble();
                System.out.print("Nhap chieu rong: ");
                double width = scanner.nextDouble();
                System.out.print("Nhap chieu cao: ");
                double height = scanner.nextDouble();
                shape = new Rectangle(new Point(rx, ry), width, height);
                break;

            default:
                System.out.println("Lua chon khong hop le!");
        }

        if (shape != null) {
            shapes.add(shape);
            System.out.println("Da them: " + shape);
        }
    }

    // ===== 3. Hien thi danh sach =====
    private static void hienThiDanhSach(List<IShape> shapes) {
        if (shapes.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n--- DANH SACH CAC HINH ---");
        for (int i = 0; i < shapes.size(); i++) {
            IShape s = shapes.get(i);
            System.out.printf("[%d] %s%n", i, s);
            System.out.printf("     Dien tich: %.2f | Chu vi: %.2f | Tam: %s%n",
                    s.calculateArea(), s.calculatePerimeter(), s.getCenter());
        }
        System.out.println("Tong so hinh: " + shapes.size());
    }

    // ===== 4. Tong chu vi va dien tich =====
    private static void tinhTongChuViDienTich(List<IShape> shapes) {
        if (shapes.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        double tongDienTich = 0;
        double tongChuVi = 0;
        for (IShape s : shapes) {
            tongDienTich += s.calculateArea();
            tongChuVi += s.calculatePerimeter();
        }
        System.out.printf("Tong dien tich: %.2f%n", tongDienTich);
        System.out.printf("Tong chu vi: %.2f%n", tongChuVi);
    }

    // ===== 5. Tim dien tich lon nhat / nho nhat =====
    private static void timDienTichLonNhatNhoNhat(List<IShape> shapes) {
        if (shapes.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        IShape maxShape = shapes.get(0);
        IShape minShape = shapes.get(0);

        for (IShape s : shapes) {
            if (s.calculateArea() > maxShape.calculateArea()) {
                maxShape = s;
            }
            if (s.calculateArea() < minShape.calculateArea()) {
                minShape = s;
            }
        }

        System.out.println("Hinh co dien tich LON NHAT:");
        System.out.printf("  %s (S = %.2f)%n", maxShape, maxShape.calculateArea());
        System.out.println("Hinh co dien tich NHO NHAT:");
        System.out.printf("  %s (S = %.2f)%n", minShape, minShape.calculateArea());
    }

    private static void tinhKhoangCachDenDiem(List<IShape> shapes, Scanner scanner) {
        if (shapes.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.print("Nhap toa do diem P - x: ");
        double px = scanner.nextDouble();
        System.out.print("Nhap toa do diem P - y: ");
        double py = scanner.nextDouble();
        Point p = new Point(px, py);

        System.out.println("\n--- KHOANG CACH TU CAC HINH DEN " + p + " ---");
        for (int i = 0; i < shapes.size(); i++) {
            IShape s = shapes.get(i);
            System.out.printf("[%d] %s => Khoang cach: %.2f%n",
                    i, s, s.calculateDistance(p));
        }
    }

   
}

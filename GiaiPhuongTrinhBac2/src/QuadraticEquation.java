public class QuadraticEquation {
    // 1. Các thuộc tính (Cấu phần dữ liệu)
    private double a;
    private double b;
    private double c;

    // 2. Hàm khởi tạo (Constructor)
    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // 3. Các hàm Getter và Setter (để lấy và cập nhật giá trị hệ số)
    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }

    public double getC() { return c; }
    public void setC(double c) { this.c = c; }

    // 4. Hàm tính Delta (b^2 - 4ac)
    public double getDiscriminant() {
        return (b * b) - (4 * a * c);
    }

    // 5. Hàm logic giải và in kết quả phương trình
    public void solve() {
        // Trường hợp đặc biệt khi a = 0 (phương trình trở thành bậc 1: bx + c = 0)
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Phương trình có vô số nghiệm.");
                } else {
                    System.out.println("Phương trình vô nghiệm.");
                }
            } else {
                double x = -c / b;
                System.out.println("Hệ số a = 0. Phương trình bậc 1 có 1 nghiệm: x = " + x);
            }
            return; // Kết thúc hàm sớm vì không cần tính delta nữa
        }

        // Trường hợp phương trình bậc 2 chuẩn (a != 0)
        double delta = getDiscriminant();

        if (delta > 0) {
            double r1 = (-b + Math.sqrt(delta)) / (2 * a);
            double r2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Phương trình có 2 nghiệm phân biệt:");
            System.out.println("x1 = " + r1);
            System.out.println("x2 = " + r2);
        } else if (delta == 0) {
            double r = -b / (2 * a);
            System.out.println("Phương trình có nghiệm kép: x1 = x2 = " + r);
        } else {
            System.out.println("Phương trình vô nghiệm (không có nghiệm thực).");
        }
    }
}
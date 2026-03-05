import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cau1 {
    private List<Double> pointList;
    public Cau1() {
        pointList = new ArrayList<>();
    }

    public void pointEnter() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Số lượng sinh viên không hợp lệ!");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
            double point = scanner.nextDouble();
            pointList.add(point);
        }
    }
    // tìm điểm cao nhất
    public double maxPoint() {
        if (pointList.isEmpty()) {
            return -1;
        }
        double highPoint = pointList.get(0);
        for (double points : pointList) {
            if (points > highPoint) {
                highPoint = points;
            }
        }
        return highPoint;
    }
    // sắp xếp tăng dần
    public void sortList() {
        int n = pointList.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (pointList.get(j) > pointList.get(j + 1)) {
                    double temp = pointList.get(j);
                    pointList.set(j, pointList.get(j + 1));
                    pointList.set(j + 1, temp);
                }
            }
        }
    }
    // tính điểm trung bình
    public double averagePoint() {
        if (pointList.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (double diem : pointList) {
            total += diem;
        }
        return total / pointList.size();
    }
    // đếm số sinh viên đậu, rớt
    public int[] demSinhVienDauRot() {
        int pass = 0;
        int fail = 0;
        for (double diem : pointList) {
            if (diem >= 5) {
                pass++;
            } else {
                fail++;
            }
        }
        return new int[]{pass, fail};
    }
    public void hienThiDanhSach() {
        System.out.println("Point List: " + pointList);
    }

    public static void main(String[] args) {
        Cau1 ql = new Cau1();
        ql.pointEnter();
        if (!ql.pointList.isEmpty()) {
            System.out.println("Max point: " + ql.maxPoint());

            ql.sortList();
            System.out.print("Sorted list: ");
            ql.hienThiDanhSach();

            System.out.printf("Average: %.2f\n", ql.averagePoint());

            int[] ketQua = ql.demSinhVienDauRot();
            System.out.println("Pass: " + ketQua[0]);
            System.out.println("Fail: " + ketQua[1]);
        }
    }
}
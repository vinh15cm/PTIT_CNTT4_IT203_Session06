package ra.edu.baitap;

public class Bai_3 {
    public static void main(String[] args) {
        Product p = new Product("SP01","Laptop",15000000);
        System.out.println("=== THONG TIN SAN PHAM BAN DAU ===");
        p.hienThiThongTin();

        System.out.println("=== thu set gia ban ===");
        p.setGiaBan(-5000);
        p.hienThiThongTin();
        p.setGiaBan(6000000);
        p.hienThiThongTin();

    }
}

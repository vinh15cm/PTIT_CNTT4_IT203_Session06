package ra.edu.baitap;

public class Bai_2 {
    public static void main(String[] args) {
        Account acc = new Account(
                "vinh123",
                "123456",
                "vinh@gmail.com"
        );
        System.out.println("=== THONG TIN BAN DAU ===");
        acc.hienThiThongTin();
        // doi mat khau
        acc.doiMatKhau("newPassword2016");
        System.out.println("\n=== SAU KHI DOI MAT KHAU ===");
        acc.hienThiThongTin();
    }
}

package ra.edu.baitap;

public class Bai_6 {
    public static void main(String[] args) {
        // user hop le
        User u1 = new User(
                1,
                "vinh123",
                "123456",
                "vinh@gmail.com"
        );
        System.out.println("===USER 1 (jop le)===");
        u1.hienThiThongTin();

        System.out.println("===USER 2 (khong hop le)===");
        User u2 = new User(
                2,
                "testuser",
                "",
                "Sai_email"
        );
        u2.hienThiThongTin();
        System.out.println("\n Cap nhat user 2");
        u2.setPassword("newpass123");
        u2.setEmail("testuser@yahoo.com");
        u2.hienThiThongTin();
    }
}

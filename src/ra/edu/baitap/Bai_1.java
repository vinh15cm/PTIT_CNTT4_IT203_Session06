package ra.edu.baitap;

public class Bai_1 {
    public static void main(String[] args) {
        // sv1
        Student sv1 = new Student(
                "SV01",
                "Nguyen Van A",
                2003,
                8.5
        );
        Student sv2 = new Student(
                "SV02",
                "Tran Thi B",
                2002,
                9.5
        );
        // hien thi thong tin
        System.out.println("===Thong tin SV1=== :");
        sv1.hienThiThongTin();
        System.out.println("===Thong tin SV2=== :");
        sv2.hienThiThongTin();

    }
}

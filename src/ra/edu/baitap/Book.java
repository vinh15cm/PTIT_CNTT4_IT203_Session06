package ra.edu.baitap;

public class Book {
    private String maSach;
    private String tenSach;
    private double gia;

    public Book(String maSach, String tenSach, double gia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.gia = gia;
    }
    // hien thi

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Gia: " + gia);
    }
}


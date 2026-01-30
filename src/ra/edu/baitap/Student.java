package ra.edu.baitap;

public class Student {
    // thuoc tinh
    private String maSV;
    private String hoTen;
    private int namSinh;
    private double diemTrungBinh;

    //constructor co tham so

    public Student(String maSV, String hoTen, int namSinh, double diemTrungBinh) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.diemTrungBinh = diemTrungBinh;
    }
    // phuong thuc hien thi thong tin
    public void hienThiThongTin(){
        System.out.println("Ma sinh vien: " + maSV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Nam sinh: " + namSinh);
        System.out.println("Diem trung binh: " + diemTrungBinh);

    }
}

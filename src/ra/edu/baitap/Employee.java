package ra.edu.baitap;

public class Employee {
    // thuoc tinh
    private String maNV;
    private String tenNV;
    private double luong;
    // constructor ko tham so
    public Employee(){
        this.maNV ="Chua co";
        this.tenNV ="Chua co";
        this.luong =0;
    }
    // constructor co ma va ten
    public Employee(String maNV, String tenNV) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.luong = 0;
    }
    // co day du tat ca


    public Employee(String tenNV, String maNV, double luong) {
        this.tenNV = tenNV;
        this.maNV = maNV;
        this.luong = luong;
    }
    // phuong thuc hien thi
    public void hienThiThongTin(){
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ten NV: " + tenNV);
        System.out.println("Luong: " + luong);
    }
}

package ra.edu.product;
public class Player {
    // thuoc tinh
    private String maCauThu;
    private String hoTen;
    private String gioiTinh;
    private String ngaySinh;
    private String queQuan;
    private String viTri;
    private double giaTriChuyenNhuong;

    // 2, construtor co tham so

    public Player(String maCauThu, String hoTen, String gioiTinh,
                  String ngaySinh, String queQuan,
                  String viTri, double giaTriChuyenNhuong) {
        this.maCauThu = maCauThu;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
        this.viTri = viTri;
        this.giaTriChuyenNhuong = giaTriChuyenNhuong;
    }
// contructor khong tham so
    public Player() {

    }

    public void setMaCauThu(String maCauThu) {
        this.maCauThu = maCauThu;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }

    public void setViTri(String viTri) {
        this.viTri = viTri;
    }

    public void setGiaTriChuyenNhuong(double giaTriChuyenNhuong) {
        this.giaTriChuyenNhuong = giaTriChuyenNhuong;
    }
    public void hienThiThongTin(){
        System.out.println("Ma cau thu: " + maCauThu);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Gioi tinh: " + gioiTinh);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Que quan: " + queQuan);
        System.out.println("Vi tri thi dau: " + viTri);
        System.out.println("Gia tri chuyen nhuong: " + giaTriChuyenNhuong);
    }
}





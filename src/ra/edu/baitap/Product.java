package ra.edu.baitap;

public class Product {
    // thuoc tinh private (khong truy cap truc tiep)
    private String maSP;
    private String tenSP;
    private int giaBan;

    // constructor

    public Product(String maSP,String tenSP, int giaBan) {
        this.maSP = maSP;
        this.giaBan = giaBan;
        this.tenSP = tenSP;
    }



    // Getter
    public String getMaSP(){
        return maSP;
    }
    public String getTenSP() {
        return tenSP;
    }
    public double getGiaBan(int i) {
        return giaBan;
    }

    // setter (kiem tra co dieu kien)
    public void setGiaBan(int giaBan){
        if (giaBan > 0) {
            this.giaBan = giaBan;
        }else{
            System.out.println("Gia ban khong hop le !");
        }
    }
    // hien thi thong tin
    public void hienThiThongTin(){
        System.out.println("Ma SP: " + maSP);
        System.out.println("Ten SP: " + tenSP);
        System.out.println("Gia ban: " + giaBan);
    }
}

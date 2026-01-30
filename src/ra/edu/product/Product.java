package ra.edu.product;

import java.util.Date;

public class Product {
    private String proId;
    private String proName;
    private String producer;
    private int yearMaking;
    private Date expireDate;
    private int quantity;
    private double price;

    public Product(String proId, String proName, String producer, int yearMaking, Date expireDate, int quantity, double price) {
        this.proId = proId;
        this.proName = proName;
        this.producer = producer;
        this.yearMaking = yearMaking;
        this.expireDate = expireDate;
        this.quantity = quantity;
        this.price = price;
    }

    public Product(){

    }



    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
    // click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    public static class Main {
        public static void main(String[] args) {
            // doi tuong 1 : constructor khong tham so
            Player p1 = new Player();
            p1.setMaCauThu("CT01");
            p1.setHoTen("Nguyen Van A");
            p1.setGioiTinh("Nam");
            p1.setNgaySinh("01/01.2000");
            p1.setQueQuan("Ha Noi");
            p1.setViTri("Tien dao");
            p1.setGiaTriChuyenNhuong(15_000_000);

            // doi tuong 2 : constructor co tham so
            Player p2 = new Player(
                    "CT02",
                    "Tran Van B",
                    "Nam",
                    "10/10/1999",
                    "Da Nang",
                    "Hau ve",
                    12_000_000
            );
            //hien thi thong tin
                    System.out.println("Thong tin cau thu 1 :");
            p1.hienThiThongTin();
            System.out.println("Thong tin cau thu 2 :");
            p2.hienThiThongTin();



        }
    }
}

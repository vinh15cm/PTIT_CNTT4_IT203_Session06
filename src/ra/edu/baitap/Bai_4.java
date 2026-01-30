package ra.edu.baitap;

public class Bai_4 {
    public static void main(String[] args) {
        // doi tuong ko tham so
        Employee e1 = new Employee();
        // doi tuong co ma va ten
        Employee e2 = new Employee("NV01","Nguyen Van A");
        // doi tuong 3 : constuctor day du
        Employee e3 = new Employee("NV02","Tran Thi B",12000000);
        System.out.println("Nhan vien 1 :");
        e1.hienThiThongTin();
        System.out.println("Nhan vien 2 :");
        e2.hienThiThongTin();
        System.out.println("Nhan vien 3 :");
        e3.hienThiThongTin();

    }
}

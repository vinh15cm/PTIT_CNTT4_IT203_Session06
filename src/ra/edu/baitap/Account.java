package ra.edu.baitap;

public class Account {
    private String username;
    private String password;
    private  String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
    // phuong thuc doi mat khau
    public  void doiMatKhau(String matKhauMoi){
        this.password = matKhauMoi;
    }
    public void hienThiThongTin(){
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******** ");
    }
}


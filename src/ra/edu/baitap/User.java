package ra.edu.baitap;

public class User {
    private int id;
    private String username;
    private String password;
    private String email;

    // constructor

    public User(int id, String email, String password, String username) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.username = username;
    }
    //getter

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    // setter passord (ko cho rong)
    public void setPassword(String password){
        if(password != null && !password.trim().isEmpty()){
            this.password = password;
        }else{
            System.out.println("Password khong duoc rong");
        }
    }
// setter email bang regex
    public void setEmail(String email){
        String emailRegex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        if (emailRegex != null && email.matches(emailRegex)) {
            this.email = email;
        }else {
            System.out.println("Email khong hop le !");
        }
    }
    // hien thi thong tin an
    public void hienThiThongTin(){
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******** " );


    }
}

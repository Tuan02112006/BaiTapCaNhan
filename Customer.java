public class Customer extends Person {
    private String email;
    private String cccd;

    public Customer(String ten, String sdt, String email, String cccd) {
        super(ten, sdt);
        this.email = email;
        this.cccd = cccd;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Khach hang: " + ten + " - Email: " + email);
    }
}

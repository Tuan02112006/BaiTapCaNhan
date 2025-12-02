public class Staff extends Person {
    private String chucVu;
    private double luong;

    public double getLuong(){
        return luong;
    }

    public String getChucVu(){
        return chucVu;
    }

    public Staff(String ten, String sdt, String chucVu, double luong) {
        super(ten, sdt);
        this.chucVu = chucVu;
        this.luong = luong;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Nhan vien: " + ten + " - Chuc vu: " + chucVu);
    }
}

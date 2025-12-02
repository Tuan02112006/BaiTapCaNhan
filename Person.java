public abstract class Person {
    protected String ten;
    protected String sdt;

    public Person(String ten, String sdt) {
        this.ten = ten;
        this.sdt = sdt;
    }

    public String getTen() {
        return ten;
    }

    public String getSdt() {
        return sdt;
    }

    public abstract void hienThiThongTin();
}

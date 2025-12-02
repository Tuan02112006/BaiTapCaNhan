public class Ticket {
    private String maVe;
    private Seat ghe;
    private double gia;
    private CinemaRoom phong;

    public Ticket(String maVe, Seat ghe, double gia, CinemaRoom phong) {
        this.maVe = maVe;
        this.ghe = ghe;
        this.gia = gia;
        this.phong = phong;
    }

    public double getGia() { return gia; }
    public Seat getGhe() { return ghe; }
    public CinemaRoom getPhong() { return phong; }

    public void hienThi() {
        System.out.println("Mã vé: " + maVe +
                " - Rạp: " + phong.getMaPhong() +
                " - Ghế: " + ghe.getSoGhe() +
                " - Giá: " + String.format("%,.0f", gia) + " VND");
    }
}
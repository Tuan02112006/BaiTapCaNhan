import java.util.*;

public class Booking {
    private String maBooking;
    private Customer khach;
    private ShowTime suat;
    private List<Ticket> dsVe = new ArrayList<>();
    private Payment payment;

    public Booking(String maBooking, Customer khach, ShowTime suat, Payment payment) {
        this.maBooking = maBooking;
        this.khach = khach;
        this.suat = suat;
        this.payment = payment;
    }

    public void themVe(Ticket ve) {
        dsVe.add(ve);
    }

    public void thanhToan() {
        double tong = dsVe.stream().mapToDouble(Ticket::getGia).sum();
        System.out.println("\n--- THANH TOÁN ---");
        System.out.println("Tổng tiền: " + String.format("%,.0f", tong) + " VND");
        payment.pay(tong);
    }

    public List<Seat> getDanhSachGheDaDat() {
        List<Seat> gheDaDat = new ArrayList<>();
        for (Ticket ve : dsVe) {
            gheDaDat.add(ve.getGhe());
        }
        return gheDaDat;
    }

    public ShowTime getSuat() {
        return suat;
    }

    public Customer getKhach() {
        return khach;
    }

    public List<Ticket> getDsVe() {
        return dsVe;
    }

    @Override
    public String toString() {
        double tongTien = dsVe.stream().mapToDouble(Ticket::getGia).sum();
        return "Mã Booking: " + maBooking +
                " - Khách: " + khach.getTen() +
                " - Phim: " + (suat != null ? suat.getPhim().getTen() : "N/A") +
                " - Số vé: " + dsVe.size() +
                " - Tổng tiền: " + String.format("%,.0f", tongTien) + " VND";
    }
}
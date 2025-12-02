import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ShowTime {
    private LocalDateTime thoiGian;
    private Movie phim;
    private CinemaRoom phong;

    public ShowTime(LocalDateTime thoiGian, Movie phim, CinemaRoom phong) {
        this.thoiGian = thoiGian;
        this.phim = phim;
        this.phong = phong;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }

    public Movie getPhim() {
        return phim;
    }

    public CinemaRoom getPhong() {
        return phong;
    }

    public String getThoiGianFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return thoiGian.format(formatter);
    }

    public void hienThiThongTin() {
        System.out.println("Suất: " + getThoiGianFormatted() +
                " | Phòng: " + phong.getMaPhong() +
                " (" + phong.getLoaiPhong() + ")");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ShowTime showTime = (ShowTime) obj;
        return thoiGian.equals(showTime.thoiGian) &&
                phong.equals(showTime.phong);
    }
}
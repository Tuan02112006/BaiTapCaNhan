import java.util.*;

public class Movie {
    private String ten;
    private String theLoai;
    private int thoiLuong;
    private int doTuoi;
    private List<ShowTime> danhSachSuat = new ArrayList<>();

    public Movie(String ten, String theLoai, int thoiLuong, int doTuoi) {
        this.ten = ten;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.doTuoi = doTuoi;
    }

    public void themSuat(ShowTime suat) {
        danhSachSuat.add(suat);
    }

    public String getTen() {
        return ten;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public int getDoTuoi() {
        return doTuoi;
    }

    public List<ShowTime> getDanhSachSuat() {
        return danhSachSuat;
    }
}
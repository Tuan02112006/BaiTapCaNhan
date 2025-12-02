import java.util.*;

public class CinemaRoom {
    private String maPhong;
    private String loaiPhong;
    private int soHang;
    private int soCot;
    private List<Seat> danhSachGhe = new ArrayList<>();

    public CinemaRoom(String maPhong, String loaiPhong, int soHang, int soCot) {
        this.maPhong = maPhong;
        this.loaiPhong = loaiPhong;
        this.soHang = soHang;
        this.soCot = soCot;
        khoiTaoDanhSachGhe();
    }

    private void khoiTaoDanhSachGhe() {
        char[] hang = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'};
        for (int i = 0; i < soHang; i++) {
            for (int j = 1; j <= soCot; j++) {
                String soGhe = hang[i] + String.valueOf(j);
                String loaiGhe = (i < 2) ? "VIP" : "Thuong";
                themGhe(new Seat(soGhe, loaiGhe));
            }
        }
    }

    public void hienThiMaTranGhe(List<Seat> gheDaDat) {
        System.out.println("\n--- MÀN HÌNH ---");
        System.out.println("   " + "-".repeat(soCot * 4));

        char[] hang = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'};

        for (int i = 0; i < soHang; i++) {
            System.out.print(hang[i] + " |");
            for (int j = 1; j <= soCot; j++) {
                String soGhe = hang[i] + String.valueOf(j);
                boolean daDat = false;

                for (Seat ghe : gheDaDat) {
                    if (ghe.getSoGhe().equals(soGhe)) {
                        daDat = true;
                        break;
                    }
                }

                if (daDat) {
                    System.out.print("[X] ");
                } else {
                    String loaiGhe = (i < 2) ? "V" : "T";
                    System.out.print("[" + loaiGhe + "] ");
                }
            }
            System.out.println();
        }

        System.out.println("\nChú thích: [T] Ghế thường | [V] Ghế VIP | [X] Ghế đã đặt");
        System.out.print("   ");
        for (int j = 1; j <= soCot; j++) {
            System.out.printf("%-4d", j);
        }
        System.out.println();
    }

    public void themGhe(Seat ghe) {
        danhSachGhe.add(ghe);
    }

    public List<Seat> getDanhSachGhe() {
        return danhSachGhe;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public int getSoHang() {
        return soHang;
    }

    public int getSoCot() {
        return soCot;
    }
}
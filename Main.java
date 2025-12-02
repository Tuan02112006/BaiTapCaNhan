import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static List<Customer> dsKhach = new ArrayList<>();
    private static List<Staff> dsNhanVien = new ArrayList<>();
    private static List<Movie> dsPhim = new ArrayList<>();
    private static List<Booking> dsDatVe = new ArrayList<>();
    private static List<CinemaRoom> dsPhong = new ArrayList<>();
    private static List<ShowTime> dsSuatChieu = new ArrayList<>();

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ RẠP CHIẾU PHIM =====");
            System.out.println("1. Menu Khách Hàng");
            System.out.println("2. Menu Rạp Phim");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon = nhapSoNguyen();

            switch (chon) {
                case 1 -> menuKhachHang();
                case 2 -> menuRapPhim();
                case 0 -> System.out.println("Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }

    private static void menuKhachHang() {
        int chon;
        do {
            System.out.println("\n--- MENU KHÁCH HÀNG ---");
            System.out.println("1. Đăng ký khách hàng");
            System.out.println("2. Xem danh sách khách hàng");
            System.out.println("3. Đặt vé");
            System.out.println("4. Xem danh sách đặt vé");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            chon = nhapSoNguyen();

            switch (chon) {
                case 1 -> dangKyKhachHang();
                case 2 -> xemDanhSachKhachHang();
                case 3 -> datVe();
                case 4 -> xemDanhSachDatVe();
                case 0 -> {}
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }

    private static void menuRapPhim() {
        int chon;
        do {
            System.out.println("\n--- MENU RẠP PHIM ---");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Xem danh sách phim");
            System.out.println("3. Thêm phòng chiếu");
            System.out.println("4. Xem danh sách phòng chiếu");
            System.out.println("5. Thêm suất chiếu");
            System.out.println("6. Xem danh sách suất chiếu");
            System.out.println("7. Thêm nhân viên");
            System.out.println("8. Xem danh sách nhân viên");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            chon = nhapSoNguyen();

            switch (chon) {
                case 1 -> themPhim();
                case 2 -> xemDanhSachPhim();
                case 3 -> themPhongChieu();
                case 4 -> xemDanhSachPhongChieu();
                case 5 -> themSuatChieu();
                case 6 -> xemDanhSachSuatChieu();
                case 7 -> themNhanVien();
                case 8 -> xemDanhSachNhanVien();
                case 0 -> {}
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }

    private static void dangKyKhachHang() {
        System.out.print("Nhập tên khách hàng: ");
        String ten = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String sdt = sc.nextLine();
        System.out.print("Nhập email: ");
        String email = sc.nextLine();
        System.out.print("Nhập số CCCD: ");
        String cccd = sc.nextLine();

        Customer khach = new Customer(ten, sdt, email, cccd);
        dsKhach.add(khach);
        System.out.println("Đăng ký thành công!");
    }

    private static void xemDanhSachKhachHang() {
        if (dsKhach.isEmpty()) {
            System.out.println("Chưa có khách hàng nào!");
            return;
        }
        System.out.println("\n--- DANH SÁCH KHÁCH HÀNG ---");
        for (Customer c : dsKhach) {
            System.out.println("- " + c.getTen() + " | " + c.getSdt() + " | " + c.getEmail());
        }
    }

    private static void datVe() {
        if (dsKhach.isEmpty()) {
            System.out.println("Chưa có khách hàng nào trong hệ thống. Hãy đăng ký trước!");
            return;
        }

        // Chọn khách hàng
        System.out.println("\n--- CHỌN KHÁCH HÀNG ---");
        for (int i = 0; i < dsKhach.size(); i++) {
            System.out.println((i + 1) + ". " + dsKhach.get(i).getTen());
        }
        System.out.print("Chọn khách hàng: ");
        int chonKhach = nhapSoNguyen();
        if (chonKhach < 1 || chonKhach > dsKhach.size()) {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }
        Customer khach = dsKhach.get(chonKhach - 1);

        // Chọn phim
        System.out.println("\n--- CHỌN PHIM ---");
        for (int i = 0; i < dsPhim.size(); i++) {
            Movie phim = dsPhim.get(i);
            System.out.println((i + 1) + ". " + phim.getTen() +
                    " (" + phim.getTheLoai() + " - " + phim.getThoiLuong() + " phút - " +
                    "Giới hạn tuổi: " + phim.getDoTuoi() + "+)");
        }
        System.out.print("Chọn phim: ");
        int chonPhim = nhapSoNguyen();
        if (chonPhim < 1 || chonPhim > dsPhim.size()) {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }
        Movie phim = dsPhim.get(chonPhim - 1);

        // Kiểm tra độ tuổi
        System.out.print("Nhập tuổi của khách hàng: ");
        int tuoi = nhapSoNguyen();
        if (tuoi < phim.getDoTuoi()) {
            System.out.println("Khách hàng không đủ tuổi xem phim này!");
            return;
        }

        // Chọn suất chiếu
        List<ShowTime> suatCuaPhim = phim.getDanhSachSuat();
        if (suatCuaPhim.isEmpty()) {
            System.out.println("Phim này chưa có suất chiếu!");
            return;
        }

        System.out.println("\n--- CHỌN SUẤT CHIẾU ---");
        for (int i = 0; i < suatCuaPhim.size(); i++) {
            System.out.print((i + 1) + ". ");
            suatCuaPhim.get(i).hienThiThongTin();
        }
        System.out.print("Chọn suất chiếu: ");
        int chonSuat = nhapSoNguyen();
        if (chonSuat < 1 || chonSuat > suatCuaPhim.size()) {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }
        ShowTime suat = suatCuaPhim.get(chonSuat - 1);

        // Lấy danh sách ghế đã đặt cho suất này
        List<Seat> gheDaDat = new ArrayList<>();
        for (Booking booking : dsDatVe) {
            if (booking.getSuat() != null && booking.getSuat().equals(suat)) {
                gheDaDat.addAll(booking.getDanhSachGheDaDat());
            }
        }

        // Hiển thị ma trận ghế
        CinemaRoom phong = suat.getPhong();
        phong.hienThiMaTranGhe(gheDaDat);

        // Chọn ghế
        System.out.println("\n--- CHỌN GHẾ ---");
        System.out.print("Nhập số ghế (ví dụ: A3, B5): ");
        String soGhe = sc.nextLine().toUpperCase();

        // Kiểm tra ghế có hợp lệ không
        boolean gheHopLe = false;
        Seat gheDuocChon = null;
        for (Seat ghe : phong.getDanhSachGhe()) {
            if (ghe.getSoGhe().equals(soGhe)) {
                gheHopLe = true;
                gheDuocChon = ghe;
                break;
            }
        }

        if (!gheHopLe) {
            System.out.println("Ghế không tồn tại!");
            return;
        }

        // Kiểm tra ghế đã đặt chưa
        for (Seat ghe : gheDaDat) {
            if (ghe.getSoGhe().equals(soGhe)) {
                System.out.println("Ghế đã được đặt! Vui lòng chọn ghế khác.");
                return;
            }
        }

        // Tính giá vé
        double giaVe = 60000; // Giá cơ bản
        if (gheDuocChon.getLoaiGhe().equals("VIP")) {
            giaVe *= 1.5; // Ghế VIP đắt hơn 50%
        }
        if (phong.getLoaiPhong().equals("3D")) {
            giaVe *= 1.3; // Phòng 3D đắt hơn 30%
        }
        if (phong.getLoaiPhong().equals("IMAX")) {
            giaVe *= 1.8; // Phòng IMAX đắt hơn 80%
        }

        System.out.println("Giá vé: " + String.format("%,.0f", giaVe) + " VND");
        System.out.print("Xác nhận đặt vé (1: Có, 0: Không): ");
        int xacNhan = nhapSoNguyen();

        if (xacNhan == 1) {
            System.out.println("\n--- CHỌN PHƯƠNG THỨC THANH TOÁN ---");
            System.out.println("1. Tiền mặt");
            System.out.println("2. Ngân hàng/Ví điện tử");
            System.out.print("Chọn: ");
            int chonPTTT = nhapSoNguyen();

            Payment payment;
            if (chonPTTT == 1) {
                payment = new CashPayment();
            } else if (chonPTTT == 2) {
                System.out.println("\n--- CHỌN LOẠI THANH TOÁN ---");
                System.out.println("1. Thẻ ngân hàng");
                System.out.println("2. Ví điện tử");
                System.out.print("Chọn: ");
                int chonLoai = nhapSoNguyen();

                if (chonLoai == 1) {
                    payment = new EWalletPayment("BANK");
                } else if (chonLoai == 2) {
                    payment = new EWalletPayment("EWALLET");
                } else {
                    System.out.println("Lựa chọn không hợp lệ, mặc định dùng ví điện tử!");
                    payment = new EWalletPayment("EWALLET");
                }
            } else {
                System.out.println("Lựa chọn không hợp lệ, mặc định dùng tiền mặt!");
                payment = new CashPayment();
            }

            // Tạo mã vé: Lấy số từ mã phòng + Ghế (ví dụ: 01A3)
            String maPhongSo = phong.getMaPhong().replaceAll("[^0-9]", ""); // Lấy số từ mã phòng
            if (maPhongSo.isEmpty()) {
                maPhongSo = "01"; // Mặc định nếu không có số
            }
            String maVe = maPhongSo + soGhe; // Ví dụ: 01A3

            // Tạo vé và booking
            Ticket ve = new Ticket(maVe, gheDuocChon, giaVe, phong);
            String maBooking = "B" + (dsDatVe.size() + 1);
            Booking datVe = new Booking(maBooking, khach, suat, payment);
            datVe.themVe(ve);
            datVe.thanhToan();
            dsDatVe.add(datVe);

            System.out.println("\n✅ ĐẶT VÉ THÀNH CÔNG!");
            System.out.println("════════════════════════════════");
            System.out.println("Mã vé: " + maVe);
            System.out.println("Rạp: " + phong.getMaPhong() + " (" + phong.getLoaiPhong() + ")");
            System.out.println("Ghế: " + soGhe + " [" + gheDuocChon.getLoaiGhe() + "]");
            System.out.println("Giá: " + String.format("%,.0f", giaVe) + " VND");
            System.out.println("Khách hàng: " + khach.getTen());
            System.out.println("Phim: " + phim.getTen());
            System.out.println("Suất chiếu: " + suat.getThoiGianFormatted());
            System.out.println("════════════════════════════════");
        } else {
            System.out.println("Đã hủy đặt vé!");
        }
    }

    private static void xemDanhSachDatVe() {
        if (dsDatVe.isEmpty()) {
            System.out.println("Chưa có vé nào được đặt!");
            return;
        }
        System.out.println("\n--- DANH SÁCH ĐẶT VÉ ---");
        for (Booking b : dsDatVe) {
            System.out.println("- " + b.toString());
        }
    }

    private static void themPhim() {
        System.out.print("Nhập tên phim: ");
        String ten = sc.nextLine();
        System.out.print("Nhập thể loại: ");
        String theLoai = sc.nextLine();
        System.out.print("Nhập thời lượng (phút): ");
        int thoiLuong = nhapSoNguyen();
        System.out.print("Nhập độ tuổi giới hạn: ");
        int gioiHan = nhapSoNguyen();

        Movie phim = new Movie(ten, theLoai, thoiLuong, gioiHan);
        dsPhim.add(phim);
        System.out.println("Thêm phim thành công!");

        // Hỏi có muốn thêm suất chiếu ngay không
        System.out.print("\nBạn có muốn thêm suất chiếu cho phim này ngay bây giờ? (1: Có, 0: Không): ");
        int themSuat = nhapSoNguyen();

        if (themSuat == 1) {
            themSuatChieuChoPhim(phim);
        }
    }

    private static void themSuatChieuChoPhim(Movie phim) {
        if (dsPhong.isEmpty()) {
            System.out.println("Chưa có phòng chiếu nào. Vui lòng thêm phòng chiếu trước!");
            return;
        }

        int tiepTuc;
        do {
            System.out.println("\n--- THÊM SUẤT CHIẾU CHO PHIM: " + phim.getTen() + " ---");

            // Hiển thị danh sách phòng có sẵn
            System.out.println("Danh sách phòng chiếu:");
            for (int i = 0; i < dsPhong.size(); i++) {
                CinemaRoom phong = dsPhong.get(i);
                System.out.println((i + 1) + ". " + phong.getMaPhong() +
                        " - " + phong.getLoaiPhong() +
                        " (" + phong.getSoHang() + "x" + phong.getSoCot() + ")");
            }

            // Chọn phòng
            System.out.print("Chọn phòng chiếu: ");
            int chonPhong = nhapSoNguyen();
            if (chonPhong < 1 || chonPhong > dsPhong.size()) {
                System.out.println("Lựa chọn không hợp lệ!");
                return;
            }
            CinemaRoom phongChieu = dsPhong.get(chonPhong - 1);

            // Nhập ngày chiếu
            System.out.println("\nNhập thông tin ngày chiếu:");
            System.out.print("Nhập ngày (dd): ");
            int ngay = nhapSoNguyen();
            System.out.print("Nhập tháng (mm): ");
            int thang = nhapSoNguyen();
            System.out.print("Nhập năm (yyyy): ");
            int nam = nhapSoNguyen();

            // Nhập giờ chiếu
            System.out.println("\nNhập thông tin giờ chiếu:");
            System.out.print("Nhập giờ (0-23): ");
            int gio = nhapSoNguyen();
            System.out.print("Nhập phút (0-59): ");
            int phut = nhapSoNguyen();

            try {
                // Tạo LocalDateTime
                LocalDateTime thoiGianChieu = LocalDateTime.of(nam, thang, ngay, gio, phut);

                // Kiểm tra thời gian không được trong quá khứ
                if (thoiGianChieu.isBefore(LocalDateTime.now())) {
                    System.out.println("Thời gian chiếu không được trong quá khứ!");
                    return;
                }

                // Kiểm tra trùng suất chiếu trong cùng phòng
                for (ShowTime existing : dsSuatChieu) {
                    if (existing.getPhong().equals(phongChieu) &&
                            existing.getThoiGian().equals(thoiGianChieu)) {
                        System.out.println("Phòng này đã có suất chiếu vào thời gian này!");
                        return;
                    }
                }

                // Tạo suất chiếu
                ShowTime suatChieu = new ShowTime(thoiGianChieu, phim, phongChieu);
                phim.themSuat(suatChieu);
                dsSuatChieu.add(suatChieu);

                System.out.println("✅ Thêm suất chiếu thành công!");
                System.out.println("Thời gian: " + suatChieu.getThoiGianFormatted());
                System.out.println("Phòng: " + phongChieu.getMaPhong());

            } catch (Exception e) {
                System.out.println("Ngày giờ không hợp lệ! Vui lòng nhập lại.");
                return;
            }

            System.out.print("\nBạn có muốn thêm suất chiếu khác cho phim này? (1: Có, 0: Không): ");
            tiepTuc = nhapSoNguyen();

        } while (tiepTuc == 1);
    }

    private static void xemDanhSachPhim() {
        if (dsPhim.isEmpty()) {
            System.out.println("Chưa có phim nào!");
            return;
        }
        System.out.println("\n--- DANH SÁCH PHIM ---");
        for (int i = 0; i < dsPhim.size(); i++) {
            Movie m = dsPhim.get(i);
            int soSuat = m.getDanhSachSuat().size();
            System.out.println((i + 1) + ". " + m.getTen() +
                    " (" + m.getTheLoai() + " - " + m.getThoiLuong() + " phút - " +
                    m.getDoTuoi() + "+) - " + soSuat + " suất chiếu");
        }
    }

    private static void themPhongChieu() {
        System.out.print("Nhập mã phòng: ");
        String maPhong = sc.nextLine();

        // Kiểm tra mã phòng trùng
        for (CinemaRoom phong : dsPhong) {
            if (phong.getMaPhong().equals(maPhong)) {
                System.out.println("Mã phòng đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập loại phòng (2D/3D/IMAX): ");
        String loaiPhong = sc.nextLine();
        System.out.print("Nhập số hàng ghế (5-10): ");
        int soHang = nhapSoNguyen();
        System.out.print("Nhập số cột ghế (8-15): ");
        int soCot = nhapSoNguyen();

        if (soHang < 5 || soHang > 10 || soCot < 8 || soCot > 15) {
            System.out.println("Số hàng/cột không hợp lệ! Số hàng: 5-10, Số cột: 8-15");
            return;
        }

        CinemaRoom phongMoi = new CinemaRoom(maPhong, loaiPhong, soHang, soCot);
        dsPhong.add(phongMoi);
        System.out.println("✅ Thêm phòng chiếu thành công!");
    }

    private static void xemDanhSachPhongChieu() {
        if (dsPhong.isEmpty()) {
            System.out.println("Chưa có phòng chiếu nào!");
            return;
        }
        System.out.println("\n--- DANH SÁCH PHÒNG CHIẾU ---");
        System.out.printf("%-10s %-10s %-12s %-10s %s\n",
                "Mã phòng", "Loại", "Kích thước", "Số ghế", "Ghế VIP");
        System.out.println("-".repeat(60));

        for (CinemaRoom phong : dsPhong) {
            int tongGhe = phong.getSoHang() * phong.getSoCot();
            int gheVIP = 2 * phong.getSoCot(); // 2 hàng đầu là VIP
            System.out.printf("%-10s %-10s %dx%-10d %-10d %d\n",
                    phong.getMaPhong(),
                    phong.getLoaiPhong(),
                    phong.getSoHang(),
                    phong.getSoCot(),
                    tongGhe,
                    gheVIP);
        }
    }

    private static void themSuatChieu() {
        if (dsPhim.isEmpty()) {
            System.out.println("Chưa có phim nào! Vui lòng thêm phim trước.");
            return;
        }

        if (dsPhong.isEmpty()) {
            System.out.println("Chưa có phòng chiếu nào! Vui lòng thêm phòng trước.");
            return;
        }

        // Chọn phim
        System.out.println("\n--- CHỌN PHIM ---");
        for (int i = 0; i < dsPhim.size(); i++) {
            Movie phim = dsPhim.get(i);
            System.out.println((i + 1) + ". " + phim.getTen() +
                    " (" + phim.getTheLoai() + ") - " +
                    phim.getDanhSachSuat().size() + " suất");
        }
        System.out.print("Chọn phim: ");
        int chonPhim = nhapSoNguyen();
        if (chonPhim < 1 || chonPhim > dsPhim.size()) {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }
        Movie phim = dsPhim.get(chonPhim - 1);

        // Gọi phương thức thêm suất chiếu cho phim đã chọn
        themSuatChieuChoPhim(phim);
    }

    private static void xemDanhSachSuatChieu() {
        if (dsSuatChieu.isEmpty()) {
            System.out.println("Chưa có suất chiếu nào!");
            return;
        }

        // Sắp xếp theo thời gian
        dsSuatChieu.sort(Comparator.comparing(ShowTime::getThoiGian));

        System.out.println("\n--- DANH SÁCH SUẤT CHIẾU ---");
        System.out.printf("%-30s %-20s %-15s %-10s %-15s\n",
                "Phim", "Thời gian", "Phòng", "Ghế trống", "Giới hạn tuổi");
        System.out.println("-".repeat(95));

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        for (ShowTime suat : dsSuatChieu) {
            // Đếm số ghế đã đặt
            int gheDaDat = 0;
            for (Booking booking : dsDatVe) {
                if (booking.getSuat() != null && booking.getSuat().equals(suat)) {
                    gheDaDat += booking.getDsVe().size();
                }
            }

            int tongGhe = suat.getPhong().getSoHang() * suat.getPhong().getSoCot();
            int gheTrong = tongGhe - gheDaDat;

            LocalDateTime thoiGian = suat.getThoiGian();
            String ngayGio = thoiGian.format(dateFormatter) + " " + thoiGian.format(timeFormatter);

            System.out.printf("%-30s %-20s %-15s %-10d %-15d\n",
                    suat.getPhim().getTen(),
                    ngayGio,
                    suat.getPhong().getMaPhong() + " (" + suat.getPhong().getLoaiPhong() + ")",
                    gheTrong,
                    suat.getPhim().getDoTuoi());
        }
    }

    private static void themNhanVien() {
        System.out.print("Nhập tên nhân viên: ");
        String ten = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String sdt = sc.nextLine();
        System.out.print("Nhập chức vụ: ");
        String chucVu = sc.nextLine();
        System.out.print("Nhập lương: ");
        double luong = nhapSoThuc();

        Staff nv = new Staff(ten, sdt, chucVu, luong);
        dsNhanVien.add(nv);
        System.out.println("Thêm nhân viên thành công!");
    }

    private static void xemDanhSachNhanVien() {
        if (dsNhanVien.isEmpty()) {
            System.out.println("Chưa có nhân viên nào!");
            return;
        }
        System.out.println("\n--- DANH SÁCH NHÂN VIÊN ---");
        for (Staff nv : dsNhanVien) {
            System.out.println("- " + nv.getTen() + " | " + nv.getChucVu() +
                    " | " + String.format("%,.0f", nv.getLuong()) + " VND");
        }
    }

    private static int nhapSoNguyen() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên: ");
            }
        }
    }

    private static double nhapSoThuc() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số: ");
            }
        }
    }
}
public class EWalletPayment implements Payment {
    private String loaiThanhToan; // "BANK" hoặc "EWALLET"

    public EWalletPayment(String loaiThanhToan) {
        this.loaiThanhToan = loaiThanhToan;
    }

    @Override
    public void pay(double amount) {
        if (loaiThanhToan.equalsIgnoreCase("BANK")) {
            System.out.println("💳 Thanh toán bằng thẻ ngân hàng: " + String.format("%,.0f", amount) + " VND");
            System.out.println("   Vui lòng quẹt thẻ tại máy POS!");
        } else {
            System.out.println("📱 Thanh toán bằng ví điện tử: " + String.format("%,.0f", amount) + " VND");
            System.out.println("   Vui lòng quét mã QR để thanh toán!");
        }
    }

    // Getter cho loại thanh toán
    public String getLoaiThanhToan() {
        return loaiThanhToan;
    }
}
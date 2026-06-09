package pembayaran;

public class VoucherHadiah implements MetodePembayaran {
    @Override
    public void bayar(double jumlah) {
        System.out.println("Memproses pembayaran Voucher sebesar: " + jumlah);
    }
}
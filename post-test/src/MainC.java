import repositori.RepositoriPesanan;
import repositori.RepositoriPesananDatabase;
import notifikasi.Notifikator;
import notifikasi.SistemEmail;
import layanan.LayananPesanan;
import pembayaran.MetodePembayaran;
import pembayaran.KartuKredit;
import pembayaran.VoucherHadiah;

public class MainC {
    public static void main(String[] args) {
      
        RepositoriPesanan repo = new RepositoriPesananDatabase();
        Notifikator notifikatorEmail = new SistemEmail();
        
        LayananPesanan layananPesanan = new LayananPesanan(repo, notifikatorEmail);

        MetodePembayaran kartuKredit = new KartuKredit();
        layananPesanan.prosesPesanan(kartuKredit, 500000);

        System.out.println("                                    ");

        MetodePembayaran voucher = new VoucherHadiah();
        layananPesanan.prosesPesanan(voucher, 150000);
    }
}
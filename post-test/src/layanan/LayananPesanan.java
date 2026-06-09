package layanan;

import pembayaran.MetodePembayaran;
import repositori.RepositoriPesanan;
import notifikasi.Notifikator;

public class LayananPesanan {
    private RepositoriPesanan repositori;
    private Notifikator notifikator;

    public LayananPesanan(RepositoriPesanan repositori, Notifikator notifikator) {
        this.repositori = repositori;
        this.notifikator = notifikator;
    }

    public void prosesPesanan(MetodePembayaran metodePembayaran, double jumlah) {
        repositori.simpanPesanan();
        metodePembayaran.bayar(jumlah);
        notifikator.kirimNotifikasi("Pesanan Anda berhasil diproses.");
    }
}
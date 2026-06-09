package pembayaran;

public class KartuKredit implements MetodePembayaran, DapatDikembalikan {
    @Override
    public void bayar(double jumlah) {
        System.out.println("Memproses pembayaran Kartu Kredit sebesar: " + jumlah);
    }

    @Override
    public void kembalikanDana(double jumlah) {
        System.out.println("Mengembalikan dana Kartu Kredit sebesar: " + jumlah);
    }
}
package repositori;

public class RepositoriPesananDatabase implements RepositoriPesanan {
    @Override
    public void simpanPesanan() {
        System.out.println("Menyimpan pesanan ke database...");
    }
}
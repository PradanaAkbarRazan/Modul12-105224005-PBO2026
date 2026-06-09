package notifikasi;

public class SistemWhatsApp implements Notifikator {
    @Override
    public void kirimNotifikasi(String pesan) {
        System.out.println("Mengirim WhatsApp: " + pesan);
    }
}
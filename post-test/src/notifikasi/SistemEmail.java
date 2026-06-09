package notifikasi;

public class SistemEmail implements Notifikator {
    @Override
    public void kirimNotifikasi(String pesan) {
        System.out.println("Mengirim Email: " + pesan);
    }
}
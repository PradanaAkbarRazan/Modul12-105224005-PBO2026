import repository.KrsRepository;
import repository.CloudNoSqlKrsRepository;
import service.SistemKRSManager;
import ukt.UktStrategy;
import ukt.MbkmUkt;

public class SiakadApp {
    public static void main(String[] args) {
        // 1. Rektorat meminta migrasi ke Cloud NoSQL? Cukup ganti di sini!
        KrsRepository database = new CloudNoSqlKrsRepository(); 
        
        // 2. Inject database ke Manager
        SistemKRSManager krsManager = new SistemKRSManager(database);
        
        // 3. Rektorat meminta penambahan skema SKS baru untuk MBKM? 
        // Cukup gunakan class MbkmUkt tanpa menyentuh kode if-else lama!
        UktStrategy jalurMbkm = new MbkmUkt();
        
        System.out.println(" Sistem Pengisian KRS Mahasiswa MBKM ");
        krsManager.prosesKrs("NIM: 2026101 - Rina", jalurMbkm);
    }
}
package service;

import repository.KrsRepository;
import ukt.UktStrategy;

public class SistemKRSManager {
    private final KrsRepository repository; // Bergantung pada abstraksi
    private final KrsValidator validator;
    private final PdfGenerator pdfGenerator;
    
    // Menerapkan Dependency Injection
    public SistemKRSManager(KrsRepository repository) {
        this.repository = repository;
        this.validator = new KrsValidator();
        this.pdfGenerator = new PdfGenerator();
    }

    public void prosesKrs(String dataMahasiswa, UktStrategy skemaUkt) {
        if (validator.validasiPrasyarat()) {
            double tagihan = skemaUkt.hitungUkt();
            System.out.println("Tagihan UKT Mahasiswa: Rp" + tagihan);
            
            // Perubahan PDF tidak akan pernah lagi merusak penyimpanan DB
            repository.simpanDataKrs(dataMahasiswa);
            pdfGenerator.cetakKrsPdf();
        } else {
            System.out.println("Gagal: Prasyarat mata kuliah belum terpenuhi.");
        }
    }
}
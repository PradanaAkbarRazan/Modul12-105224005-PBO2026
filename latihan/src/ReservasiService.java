public class ReservasiService {
    private final KeretaPenyimpanan repository;

    public ReservasiService(KeretaPenyimpanan repository) {
        this.repository = repository;
    }

    public void pesanTiket(String kode, String nik, String nama, int jumlah) 
            throws RuteTidakDitemukanException, TiketHabisException { 
        
       
        if (nik == null || nik.length() != 16 || !nik.matches("\\d+")) {
            throw new DataPenumpangTidakValidException("NIK tidak valid! Harus 16 digit angka.");
        }

        KeretaApi kereta = repository.cariBerdasarkanKode(kode);
        if (kereta == null) {
            throw new RuteTidakDitemukanException("Kode kereta '" + kode + "' tidak ditemukan.");
        }

        if (jumlah > kereta.getSisaKursi()) {
            throw new TiketHabisException(kereta.getNama(), kereta.getSisaKursi());
        }

        kereta.kurangiKursi(jumlah);
    }
}
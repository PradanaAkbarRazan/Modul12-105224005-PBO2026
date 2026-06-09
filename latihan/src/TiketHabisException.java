public class TiketHabisException extends Exception {
    public TiketHabisException(String namaKereta, int sisaKursi) {
        super("Maaf, tiket habis! Kereta " + namaKereta + " tersisa " + sisaKursi + " kursi.");
    }
}
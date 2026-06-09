class Buku { String judul; Buku(String judul) { this.judul = judul; } }
class Anggota { String nama; Anggota(String nama) { this.nama = nama; } }

class KatalogBuku {
    Buku cari(String judul) { return new Buku(judul); }
}

class ManajerPeminjaman {
    void pinjam(Anggota a, Buku b) { 
        System.out.println(a.nama + " meminjam buku " + b.judul); 
    }
}

interface KalkulatorDenda { double hitung(int hari); }
interface FormatStruk { String buat(double denda); }

class DendaStandar implements KalkulatorDenda {
    public double hitung(int hari) { return hari * 2000.0; }
}

class StrukTabel implements FormatStruk {
    public String buat(double denda) { return "| Denda | Rp" + denda + " |"; }
}

class ProsesPengembalian {
    KalkulatorDenda kalkulator;
    FormatStruk format;

    ProsesPengembalian(KalkulatorDenda k, FormatStruk f) {
        this.kalkulator = k; this.format = f;
    }

    void proses(int hari) {
        System.out.println(format.buat(kalkulator.hitung(hari)));
    }
}

public class Main {
    public static void main(String[] args) {
        // Test SRP
        new ManajerPeminjaman().pinjam(new Anggota("Budi"), new KatalogBuku().cari("Java"));
        
        // Test OCP & DIP
        new ProsesPengembalian(new DendaStandar(), new StrukTabel()).proses(3);
    }
}
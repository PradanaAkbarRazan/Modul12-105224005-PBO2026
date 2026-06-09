import java.util.ArrayList;
import java.util.List;

public class MemoriKeretaPenyimpanan implements KeretaPenyimpanan {
    private List<KeretaApi> daftarKereta;

    public MemoriKeretaPenyimpanan() {
        daftarKereta = new ArrayList<>();
        daftarKereta.add(new KeretaApi("K01", "Argo Bromo", "JKT - SBY", 50));
        daftarKereta.add(new KeretaApi("K02", "Parahyangan", "JKT - BDG", 15));
    }

    @Override
    public List<KeretaApi> ambilSemuaKereta() {
        return daftarKereta;
    }

    @Override
    public KeretaApi cariBerdasarkanKode(String kode) {
        for (KeretaApi k : daftarKereta) {
            if (k.getKode().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }
}
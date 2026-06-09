import java.util.List;

public interface KeretaPenyimpanan {
    List<KeretaApi> ambilSemuaKereta();
    KeretaApi cariBerdasarkanKode(String kode);
}
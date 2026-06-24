package repository;

public class MySqlKrsRepository implements KrsRepository {
    @Override
    public void simpanDataKrs(String dataMahasiswa) {
        System.out.println("Menyimpan ke database MySQL: " + dataMahasiswa);
    }
}
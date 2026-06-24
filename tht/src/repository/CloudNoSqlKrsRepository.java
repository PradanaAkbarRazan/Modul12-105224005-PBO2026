package repository;

public class CloudNoSqlKrsRepository implements KrsRepository {
    @Override
    public void simpanDataKrs(String dataMahasiswa) {
        System.out.println("Menyimpan ke database Cloud NoSQL: " + dataMahasiswa);
    }
}
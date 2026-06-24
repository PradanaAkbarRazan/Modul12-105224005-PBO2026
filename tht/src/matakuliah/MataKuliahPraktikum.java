package matakuliah;

public class MataKuliahPraktikum implements MataKuliah, PraktikumOperations {
    @Override
    public String getNama() { return "Praktikum PBO"; }
    @Override
    public int getSks() { return 1; }
    @Override
    public void alokasiAsistenLab() { System.out.println("Alokasi Asisten Lab berhasil."); }
    @Override
    public void cekPeralatanPraktikum() { System.out.println("Peralatan praktikum dicek."); }
}
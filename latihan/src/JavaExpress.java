// File: JavaExpress.java
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class JavaExpress {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // MERAKIT SISTEM (Dependency Injection)
        KeretaPenyimpanan gudangData = new MemoriKeretaPenyimpanan();
        ReservasiService service = new ReservasiService(gudangData);
        
        boolean isRunning = true;
        System.out.println("Selamat Datang di Sistem Reservasi JAVA EXPRESS!");

        try {
            while (isRunning) {
                System.out.println("\n=== MENU UTAMA ===");
                System.out.println("1. Lihat Jadwal Kereta");
                System.out.println("2. Pesan Tiket");
                System.out.println("3. Keluar");
                System.out.print("Pilih menu (1-3): ");

                try {
                    int pilihan = scanner.nextInt();
                    scanner.nextLine(); 

                    switch (pilihan) {
                        case 1:
                            System.out.println("\n--- JADWAL KERETA API JAVA EXPRESS ---");
                            // UI yang bertanggung jawab mencetak data
                            List<KeretaApi> jadwal = gudangData.ambilSemuaKereta();
                            for (KeretaApi k : jadwal) {
                                System.out.println("Kode: " + k.getKode() + " | Nama: " + k.getNama() + 
                                                   " | Rute: " + k.getRute() + " | Sisa Kursi: " + k.getSisaKursi());
                            }
                            break;
                        case 2:
                            System.out.print("Masukkan Kode Kereta : ");
                            String kode = scanner.nextLine();
                            System.out.print("Masukkan NIK (16 digit): ");
                            String nik = scanner.nextLine();
                            System.out.print("Masukkan Nama Penumpang: ");
                            String nama = scanner.nextLine();
                            System.out.print("Masukkan Jumlah Tiket  : ");
                            int jumlah = scanner.nextInt();
                            scanner.nextLine(); 

                            // Kirim ke Service untuk divalidasi
                            service.pesanTiket(kode, nik, nama, jumlah);
                            System.out.println("\n[INFO] Pemesanan tiket untuk " + nama + " berhasil!");
                            break;
                        case 3:
                            System.out.println("Keluar dari aplikasi...");
                            isRunning = false;
                            break;
                        default:
                            System.out.println("Pilihan tidak valid.");
                    }

                } catch (InputMismatchException e) { 
                    System.out.println("\n[ERROR] Input tidak valid! Harap masukkan angka.");
                    scanner.nextLine(); 
                } catch (DataPenumpangTidakValidException e) { 
                    System.out.println("\n[ERROR VALIDASI] " + e.getMessage());
                } catch (RuteTidakDitemukanException | TiketHabisException e) { 
                    System.out.println("\n[ERROR RESERVASI] " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("\n[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
                }
            }
        } finally { 
            System.out.println("[INFO] Membersihkan resource memori. Selesai.");
            scanner.close();
        }
    }
}
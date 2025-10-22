package tugas.pbo.pkg3;

import java.util.Scanner;


public class classlembarnovel {
     // Konstanta Konversi
    public static final int DETIK_PER_MENIT = 60;
    public static final int DETIK_PER_JAM = 3600; // 60 * 60
    public static final int DETIK_PER_HARI = 86400; // 24 * 3600

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Meminta Input Total Detik
        System.out.println("=== Program Konversi Waktu (PBO NetBeans) ===");
        System.out.print("Masukkan total waktu dalam detik: ");
        
        // Pastikan input adalah angka
        if (!input.hasNextLong()) {
            System.out.println("Input tidak valid. Harap masukkan bilangan bulat (detik).");
            return;
        }
        
        long totalDetik = input.nextLong();
        long sisaDetik = totalDetik; // Gunakan variabel ini untuk perhitungan

        System.out.println("\n--------------------------------------------------");
        System.out.println("Input Total Detik: " + totalDetik + " detik");
        System.out.println("--------------------------------------------------");

        // 2. Melakukan Konversi

        // a. Hitung Hari
        long hari = sisaDetik / DETIK_PER_HARI;
        sisaDetik %= DETIK_PER_HARI; // Sisa detik setelah dikurangi hari

        // b. Hitung Jam
        long jam = sisaDetik / DETIK_PER_JAM;
        sisaDetik %= DETIK_PER_JAM; // Sisa detik setelah dikurangi jam

        // c. Hitung Menit
        long menit = sisaDetik / DETIK_PER_MENIT;
        sisaDetik %= DETIK_PER_MENIT; // Sisa detik setelah dikurangi menit

        // d. Sisa Detik (Remaining Seconds)
        long detik = sisaDetik; 

        // 3. Menampilkan Hasil
        System.out.println("Hasil Konversi:");
        System.out.println("Hari\t: " + hari);
        System.out.println("Jam\t: " + jam);
        System.out.println("Menit\t: " + menit);
        System.out.println("Detik\t: " + detik);
        System.out.println("--------------------------------------------------");
}
}

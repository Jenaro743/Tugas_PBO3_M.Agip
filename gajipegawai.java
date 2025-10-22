package tugas.pbo.pkg3;

public class gajipegawai {
    public static void main(String[] args) {
        // --- 1. Data Karyawan (Employee Data) ---
        String nomorIndukKaryawan = "240117001";
        String namaKaryawan = "John Doe";
        String alamat = "Jl. Lorem Ipsum, Kecamatan Cianjur, Jawa Barat";
        String jabatan = "Manajer";

        // --- 2. Komponen Gaji (Salary Components) ---
        long gajiPokok_P1 = 2000000;      // P1
        long tunjanganJabatan_P2 = 300000; // P2
        long tunjanganIstri_P3 = 200000;   // P3
        long tunjanganAnak_P4 = 150000;    // P4

        // --- 3. Perhitungan (Calculation) ---
        // Total Gaji = P1 + P2 + P3 + P4
        long totalGaji = gajiPokok_P1 + tunjanganJabatan_P2 + tunjanganIstri_P3 + tunjanganAnak_P4;

        // Pajak Penghasilan = 10% x Total Gaji (Corrected for standard implementation)
        double pajakPenghasilan = 0.10 * totalGaji;

        // Gaji Bersih = Total Gaji - Pajak Penghasilan
        double gajiBersih = totalGaji - pajakPenghasilan;

        // --- 4. Tampilan Output (Display Output) ---
        System.out.println("====== Rincian Gaji Bersih Pegawai ======");
        System.out.println("Nomor Induk Karyawan : " + nomorIndukKaryawan);
        System.out.println("Nama Karyawan          : " + namaKaryawan);
        System.out.println("Alamat                 : " + alamat);
        System.out.println("Jabatan                : " + jabatan);
        System.out.println("-----------------------------------------");
        System.out.println("Gaji Pokok (P1)        : Rp " + gajiPokok_P1);
        System.out.println("Tunjangan Jabatan (P2) : Rp " + tunjanganJabatan_P2);
        System.out.println("Tunjangan Istri (P3)   : Rp " + tunjanganIstri_P3);
        System.out.println("Tunjangan Anak (P4)    : Rp " + tunjanganAnak_P4);
        System.out.println("Total Gaji             : Rp " + totalGaji);
        System.out.println("-----------------------------------------");
        System.out.printf("Pajak Penghasilan (10%%): Rp %.2f%n", pajakPenghasilan);
        System.out.println("-----------------------------------------");
        System.out.printf("Gaji Bersih            : Rp %.2f%n", gajiBersih);
        System.out.println("=========================================");
    }
}

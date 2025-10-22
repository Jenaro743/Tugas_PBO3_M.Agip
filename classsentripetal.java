package tugas.pbo.pkg3;

import java.util.Scanner;


public class classsentripetal {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variables for calculation
        double massa;     // m (kg)
        double kecepatan; // v (m/s)
        double jariJari;  // r (m)
        double gayaSentripetal; // Fc (Newton)

        System.out.println("====== Perhitungan Gaya Sentripetal (Fc) ======");
        
        // --- 1. Input Data ---
        System.out.print("Masukkan Massa benda (m) dalam kg: ");
        massa = input.nextDouble();

        System.out.print("Masukkan Kecepatan linier (v) dalam m/s: ");
        kecepatan = input.nextDouble();

        System.out.print("Masukkan Jari-jari lintasan (r) dalam m: ");
        jariJari = input.nextDouble();

        // --- 2. Perhitungan (Calculation) ---
        // Formula: Fc = (m * v^2) / r
        // Math.pow(kecepatan, 2) is used for v^2 (v squared)
        gayaSentripetal = (massa * Math.pow(kecepatan, 2)) / jariJari;

        // --- 3. Tampilan Output (Display Output) ---
        System.out.println("\n-------------------------------------------");
        System.out.printf("Massa (m)            : %.2f kg%n", massa);
        System.out.printf("Kecepatan (v)        : %.2f m/s%n", kecepatan);
        System.out.printf("Jari-jari (r)        : %.2f m%n", jariJari);
        System.out.printf("Gaya Sentripetal (Fc) : %.2f Newton%n", gayaSentripetal);
        System.out.println("===========================================");

        input.close();
}
}

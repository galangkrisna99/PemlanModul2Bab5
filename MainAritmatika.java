package bab_52;

import java.util.Scanner;

public class MainAritmatika {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        // Membuat objek Aritmatika untuk memanggil method non-static
        Aritmatika operanku = new Aritmatika();

        System.out.println("=== Operasi Pembagian (Non-Static & Return Double) ===");
        System.out.print("Masukkan angka 1 (sebagai String): ");
        String s1 = in.next();
        System.out.print("Masukkan angka 2 (sebagai String): ");
        String s2 = in.next();

        // Memanggil method dan menangkap nilai balikannya
        double hasilBagi = operanku.hitungPembagian(s1, s2);
        
        System.out.println("Hasil dari pembagian tersebut adalah : " + hasilBagi);

        System.out.println("\n=== Operasi Pengurangan (Static) ===");
        Aritmatika.hitungPengurangan(10, 5);

        in.close();
    }
}
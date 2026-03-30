package bab_52;

public class Aritmatika {

    // Method NON-STATIC untuk Penjumlahan
    public void hitungPenjumlahan(int a, int b) {
        int nilai = a + b;
        System.out.println("Hasil Penjumlahan: " + nilai);
    }

    // Method NON-STATIC dengan nilai balikan double dan parameter String
    public double hitungPembagian(String nil, String nil2) {
        // Mengonversi String ke double agar bisa dihitung
        double angka1 = Double.parseDouble(nil);
        double angka2 = Double.parseDouble(nil2);
        
        // Mengembalikan hasil pembagian
        return angka1 / angka2;
    }

    // Method STATIC untuk Perkalian
    public static void hitungPerkalian(int a, int b) {
        int nilai = a * b;
        System.out.println("Hasil Perkalian: " + nilai);
    }

    // Method STATIC untuk Pengurangan
    public static void hitungPengurangan(int a, int b) {
        int nilai = a - b;
        System.out.println("Hasil Pengurangan: " + nilai);
    }
}
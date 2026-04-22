package Jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double totalBiaya;

    // Constructor menerima jenis kendaraan
    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    // Overloading 1: Input durasi manual
    public void hitungBiaya(int durasiManual) {
        this.durasi = durasiManual;
        kalkulasiBiaya();
    }

    // Overloading 2: Input berdasarkan jam masuk dan jam keluar
    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
        if (this.durasi < 0) {
            this.durasi += 24; // Mengatasi pergantian hari jika ada
        }
        kalkulasiBiaya();
    }

    private void kalkulasiBiaya() {
        double tarifPerJam = 0;

        // Menentukan tarif dasar
        if (jenis.equalsIgnoreCase("Motor")) {
            tarifPerJam = 2000;
        } else if (jenis.equalsIgnoreCase("Mobil")) {
            tarifPerJam = 5000;
        } else if (jenis.equalsIgnoreCase("Truk")) {
            tarifPerJam = 10000;
        }

        double biaya = tarifPerJam * durasi;

        // Diskon 10% jika parkir lebih dari 5 jam
        if (durasi > 5) {
            biaya = biaya * 0.90;
        }
        this.totalBiaya = biaya;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void cetakRingkasan() {
        System.out.println("---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type\t: " + jenis);
        System.out.println("Parking Time\t: " + durasi + " hour(s)");
        System.out.println("Total Fee\t: Rp" + totalBiaya);
    }
}
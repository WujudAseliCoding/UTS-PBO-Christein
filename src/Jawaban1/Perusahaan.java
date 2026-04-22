package Jawaban1;

import java.util.ArrayList;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;

    public Perusahaan() {
        daftarKaryawan = new ArrayList<>();
    }

    // Metode mencari karyawan berdasarkan ID
    private Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }

    public void tambahKaryawan(String id, String nama, String posisi, double gaji) {
        // Validasi ID duplikat
        if (cariKaryawan(id) != null) {
            System.out.println("Gagal: ID Karyawan sudah terdaftar!");
            return;
        }
        // Validasi gaji negatif
        if (gaji < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif!");
            return;
        }

        daftarKaryawan.add(new Karyawan(id, nama, posisi, gaji));
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    public void hapusKaryawan(String id) {
        Karyawan target = cariKaryawan(id);
        // Validasi ID yang akan dihapus
        if (target != null) {
            daftarKaryawan.remove(target);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan target = cariKaryawan(id);
        if (target != null) {
            target.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public void ubahGaji(String id, double gajiBaru) {
        Karyawan target = cariKaryawan(id);
        if (target != null) {
            if (gajiBaru < 0) {
                System.out.println("Gagal: Gaji tidak boleh negatif!");
            } else {
                target.setGaji(gajiBaru);
                System.out.println("Gaji berhasil diubah.");
            }
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k.toString());
        }
    }
}
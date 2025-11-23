/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenperpustakaan;

/**
 *
 * @author Sani Rahmatani
 */
public class Peminjaman {
    // Atribut (Minimal 3)
    private String kodePeminjaman;
    private Anggota peminjam; // Relasi: memiliki 1 Anggota
    private Buku bukuDipinjam; // Relasi: memiliki 1 Buku
    private int durasiHari;

    // Constructor Berparameter
    // Composition: Menerima objek Anggota dan Buku yang sudah ada
    public Peminjaman(String kodePeminjaman, Anggota peminjam, Buku bukuDipinjam, int durasiHari) {
        this.kodePeminjaman = kodePeminjaman;
        this.peminjam = peminjam;
        this.bukuDipinjam = bukuDipinjam;
        this.durasiHari = durasiHari;
        
        // Langsung mengubah status buku saat objek Peminjaman dibuat
        bukuDipinjam.setIsDipinjam(true); // Cek status data/Ubah data
    }
    
    // Getter dan Setter
    public String getKodePeminjaman() {
        return kodePeminjaman;
    }

    public Buku getBukuDipinjam() {
        return bukuDipinjam;
    }
    
    // Method Tambahan 1: Menghitung tanggal pengembalian
    public String hitungTanggalKembali() {
        // Logika sederhana (simulasi)
        return "Pengembalian dalam " + durasiHari + " hari.";
    }

    // Method Tambahan 2: Menampilkan data peminjaman
    public void tampilkanDataPeminjaman() { // Tampilkan data
        System.out.println("--- Detail Peminjaman ---");
        System.out.println("Kode Peminjaman: " + kodePeminjaman);
        
        // Tampilkan data Anggota
        System.out.println("Data Peminjam:");
        peminjam.tampilkanInfoAnggota(); 
        
        // Tampilkan data Buku
        System.out.println("Data Buku Dipinjam (" + bukuDipinjam.getJenisBuku() + "):");
        bukuDipinjam.tampilkanInfo(); 
        
        // Cek status data/tanggal
        System.out.println(hitungTanggalKembali());
    }
    
    // Method khusus untuk mengubah status (seperti di Main/Service Class)
    public void kembalikanBuku() {
        this.bukuDipinjam.setIsDipinjam(false);
        System.out.println("\nBuku " + bukuDipinjam.getJudul() + " telah dikembalikan dan tersedia.");
    }
}

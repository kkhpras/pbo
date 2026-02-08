package com.uas.model;

public abstract class Pegawai implements IPegawai {
    protected String nama;
    protected String kode;
    protected boolean isMenikah;
    protected int jumlahAnak;
    
    // Variabel state untuk menyimpan jam kerja saat ini
    protected int jamMasuk;
    protected int jamKeluar;

    protected double gajiPokok;
    protected double transport;
    protected double rateLembur;
    protected double tunjanganIstri;
    protected double tunjanganAnak1;
    protected double tunjanganAnakLebih1;

    protected static final int JAM_MASUK_NORMAL = 7;
    protected static final int JAM_PULANG_NORMAL = 16;
    protected static final double DENDA_PER_JAM = 100000;

    public Pegawai(String nama, String kode, boolean isMenikah, int jumlahAnak) {
        this.nama = nama;
        this.kode = kode;
        this.isMenikah = isMenikah;
        this.jumlahAnak = jumlahAnak;
    }

    // Implementasi method dari Interface
    @Override
    public double hitungTotalGaji(int jamMasuk, int jamKeluar) {
        // Simpan jam kerja ke state objek agar bisa diakses method lain
        this.jamMasuk = jamMasuk;
        this.jamKeluar = jamKeluar;

        double total = gajiPokok + transport;
        
        // Memanggil method helper dari interface (atau implementasi di sini)
        total += hitungTunjanganIstri();
        total += hitungTunjanganAnak();
        total += hitungLembur();
        
        // Menggunakan method baru hitungPotongan()
        total -= hitungPotongan();
        
        return total;
    }

    @Override
    public double hitungLembur() {
        if (this.jamKeluar > JAM_PULANG_NORMAL) {
            int jamLembur = this.jamKeluar - JAM_PULANG_NORMAL;
            return jamLembur * rateLembur;
        }
        return 0;
    }

    // Method pengganti hitungDenda sesuai request
    @Override
    public double hitungPotongan() {
        double potongan = 0;
        
        if (this.jamMasuk > JAM_MASUK_NORMAL) {
            potongan += (this.jamMasuk - JAM_MASUK_NORMAL) * DENDA_PER_JAM;
        }
        
        if (this.jamKeluar < JAM_PULANG_NORMAL) {
            potongan += (JAM_PULANG_NORMAL - this.jamKeluar) * DENDA_PER_JAM;
        }
        
        return potongan;
    }

    @Override
    public double hitungTunjanganIstri() {
        return (isMenikah) ? tunjanganIstri : 0;
    }

    @Override
    public double hitungTunjanganAnak() {
        if (jumlahAnak == 1) return tunjanganAnak1;
        if (jumlahAnak > 1) return tunjanganAnakLebih1;
        return 0;
    }

    @Override
    public String getInfo() {
        return "Nama: " + nama + " | Kode: " + kode + " | Golongan: " + this.getClass().getSimpleName();
    }
}

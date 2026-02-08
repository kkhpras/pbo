package com.uas.model;

public class HRD extends Pegawai {
    public HRD(String nama, boolean isMenikah, int jumlahAnak) {
        super(nama, "HRD", isMenikah, jumlahAnak);
        this.gajiPokok = 5_000_000;
        // Sesuai permintaan transport tetap 750 Juta
        this.transport = 750_000_000; 
        this.rateLembur = 7_500;
        this.tunjanganIstri = 250_000;
        this.tunjanganAnak1 = 90_000;
        this.tunjanganAnakLebih1 = 190_000;
    }
}

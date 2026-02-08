package com.uas.model;

public class Karyawan extends Pegawai {
    public Karyawan(String nama, boolean isMenikah, int jumlahAnak) {
        super(nama, "KRY", isMenikah, jumlahAnak);
        this.gajiPokok = 1_500_000;
        this.transport = 250_000;
        this.rateLembur = 5_000;
        this.tunjanganIstri = 200_000;
        this.tunjanganAnak1 = 60_000;
        this.tunjanganAnakLebih1 = 130_000;
    }
}

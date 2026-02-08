package com.uas.model;

public class Teknisi extends Pegawai {
    public Teknisi(String nama, boolean isMenikah, int jumlahAnak) {
        super(nama, "TKN", isMenikah, jumlahAnak);
        this.gajiPokok = 3_000_000;
        this.transport = 500_000;
        this.rateLembur = 5_000;
        this.tunjanganIstri = 200_000;
        this.tunjanganAnak1 = 75_000;
        this.tunjanganAnakLebih1 = 150_000;
    }
}

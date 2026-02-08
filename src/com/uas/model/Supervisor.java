package com.uas.model;

public class Supervisor extends Pegawai {
    public Supervisor(String nama, boolean isMenikah, int jumlahAnak) {
        super(nama, "SPV", isMenikah, jumlahAnak);
        this.gajiPokok = 10_000_000;
        this.transport = 1_000_000;
        this.rateLembur = 10_000;
        this.tunjanganIstri = 300_000;
        this.tunjanganAnak1 = 100_000;
        this.tunjanganAnakLebih1 = 200_000;
    }
}

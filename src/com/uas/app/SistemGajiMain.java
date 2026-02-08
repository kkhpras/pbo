package com.uas.app;

import com.uas.model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemGajiMain {
    public static void main(String[] args) {
        List<IPegawai> daftarPegawai = new ArrayList<>();

        daftarPegawai.add(new Supervisor("Budi Santoso", true, 2));
        daftarPegawai.add(new HRD("Siti Aminah", false, 0));
        daftarPegawai.add(new Teknisi("Joko Anwar", true, 1));
        daftarPegawai.add(new Karyawan("Prasetyo", true, 3));

        System.out.println("----------------------------------------------------------");
        System.out.println("            PROGRAM PERHITUNGAN GAJI PEGAWAI             ");
        System.out.println("----------------------------------------------------------");

        for (IPegawai peg : daftarPegawai) {
            int jamMasuk = getJamMasukSample(peg);
            int jamKeluar = getJamKeluarSample(peg);
            
            double totalGaji = peg.hitungTotalGaji(jamMasuk, jamKeluar);
            
            // Menampilkan breakdown menggunakan method-method baru di Interface
            System.out.println(peg.getInfo());
            System.out.println("Presensi: Masuk " + jamMasuk + ":00 - Pulang " + jamKeluar + ":00");
            System.out.println("Detail Komponen:");
            System.out.printf("  - Lembur    : Rp %,.2f\n", peg.hitungLembur());
            System.out.printf("  - Tunj. Istri: Rp %,.2f\n", peg.hitungTunjanganIstri());
            System.out.printf("  - Tunj. Anak : Rp %,.2f\n", peg.hitungTunjanganAnak());
            System.out.printf("  - Potongan  : Rp %,.2f\n", peg.hitungPotongan());
            System.out.printf("TOTAL GAJI     : Rp %,.2f\n", totalGaji);
            System.out.println("----------------------------------------------------------");
        }
    }

    private static int getJamMasukSample(IPegawai peg) {
        if (peg instanceof Supervisor) return 7;
        if (peg instanceof HRD) return 8;
        if (peg instanceof Teknisi) return 7;
        if (peg instanceof Karyawan) return 9;
        return 7;
    }

    private static int getJamKeluarSample(IPegawai peg) {
        if (peg instanceof Supervisor) return 18;
        if (peg instanceof HRD) return 16;
        if (peg instanceof Teknisi) return 15;
        if (peg instanceof Karyawan) return 20;
        return 16;
    }
}

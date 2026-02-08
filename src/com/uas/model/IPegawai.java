package com.uas.model;

public interface IPegawai {
    // Menghitung keseluruhan gaji berdasarkan jam masuk dan keluar
    double hitungTotalGaji(int jamMasuk, int jamKeluar);
    
    // Method komponen gaji yang diminta
    double hitungLembur();
    double hitungTunjanganIstri();
    double hitungTunjanganAnak();
    double hitungPotongan();
    
    String getInfo();
}

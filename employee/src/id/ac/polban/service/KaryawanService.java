package id.ac.polban.service;

import id.ac.polban.model.Karyawan;

public class KaryawanService {

    public void cetakData(Karyawan karyawan) {
        System.out.println("=== Data Karyawan ===");
        karyawan.tampilkanInfo();
        System.out.println("----------------------");
    }

    public double hitungTotalGaji(Karyawan karyawan) {
        return karyawan.getGaji();
    }
}

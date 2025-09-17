package id.ac.polban.model;

public class Programmer extends Karyawan {
    private int jumlahBugFix;

    public Programmer(String nama, double gaji, int jumlahBugFix) {
        super(nama, gaji);
        this.jumlahBugFix = jumlahBugFix;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah Bug yang diperbaiki: " + jumlahBugFix);
    }
}

package id.ac.polban.model;

public class Karyawan {
    protected String nama;
    protected double gaji;

    public Karyawan(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Karyawan: " + nama);
        System.out.println("Gaji: " + gaji);
    }

    public double getGaji() {
        return gaji;
    }
}

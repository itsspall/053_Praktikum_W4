package id.ac.polban.model;

public class Manager extends Karyawan {
    private double tunjangan;

    public Manager(String nama, double gaji, double tunjangan) {
        super(nama, gaji);
        this.tunjangan = tunjangan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tunjangan: " + tunjangan);
        System.out.println("Total Gaji: " + (gaji + tunjangan));
    }

    public double getTotalGaji() {
        return gaji + tunjangan;
    }
}

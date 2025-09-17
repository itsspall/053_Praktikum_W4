package id.ac.polban;

import id.ac.polban.model.*;
import id.ac.polban.service.KaryawanService;

public class MainApp {
    public static void main(String[] args) {
        Karyawan k1 = new Karyawan("Budi", 5000000);
        Manager m1 = new Manager("Ani", 8000000, 3000000);
        Programmer p1 = new Programmer("Naufal", 7000000, 120);

        KaryawanService service = new KaryawanService();

        service.cetakData(k1);
        service.cetakData(m1);
        service.cetakData(p1);
    }
}

package Pertemuan10;

class Kendaraan {
    public String model;

    public void informasi() {
        System.out.println("Model : " + model);
    }
}
class Mobil extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
class Pesawat extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
class KapalLaut extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
public class Soal7 {
    public static void main(String[] args) {
        Mobil m = new Mobil();
        m.model = "SUV"; m.nama = "Fortuner"; m.jenis = "Darat";

        Pesawat p = new Pesawat();
        p.model = "Boeing 737"; p.nama = "Garuda"; p.jenis = "Udara";

        KapalLaut k = new KapalLaut();
        k.model = "Feri"; k.nama = "KM Kelud"; k.jenis = "Laut";

        m.informasi();
        p.informasi();
        k.informasi();
    }
}
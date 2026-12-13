package Pertemuan10;

class Bentuk {
    double luas() { return 0; }
}
class PersegiPanjang extends Bentuk {
    double p = 10, l = 5;
    @Override
    double luas() { return p * l; }
}
class BujurSangkar extends Bentuk {
    double s = 6;
    @Override
    double luas() { return s * s; }
}
class Segitiga extends Bentuk {
    double a = 8, t = 4;
    @Override
    double luas() { return 0.5 * a * t; }
}
class Lingkaran extends Bentuk {
    double r = 7;
    @Override
    double luas() { return Math.PI * r * r; }
}
public class HitungLuas {
    public static void main(String[] args) {
        Bentuk[] daftar = { new PersegiPanjang(), new BujurSangkar(), new Segitiga(), new Lingkaran() };
        for (Bentuk b : daftar) {
            System.out.println("Luas " + b.getClass().getSimpleName() + " = " + b.luas());
        }
    }
}
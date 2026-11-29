package Pertemuan8;

class LuasBidang {
    int lebar;
    int tinggi;

    public LuasBidang(int lebar, int tinggi) {
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public int hitungLuas() {
        return lebar * tinggi;
    }
}

class KalkulatorBidang {
    public int hitungLuasHitam(LuasBidang luar, LuasBidang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class Bidang {
    public static void main(String[] args) {
        LuasBidang bidangLuar = new LuasBidang(10, 5);
        LuasBidang bidangDalam = new LuasBidang(8, 4);

        KalkulatorBidang kalkulator = new KalkulatorBidang();
        int luasHitam = kalkulator.hitungLuasHitam(bidangLuar, bidangDalam);

        System.out.println("Luas bidang hitam = " + luasHitam);
    }
}
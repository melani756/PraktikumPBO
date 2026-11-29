package Pertemuan8;

public class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;
    private double totalHarga;

    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        this.totalHarga = hitungTotal();
    }

    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        this.totalHarga = hitungTotal();
    }

    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        this.totalHarga = hitungTotal();
    }

    private double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100.0);
        return subtotal - potongan;
    }

    public void tampilkanStruk() {
        System.out.println("=== STRUK KASIR ===");
        System.out.println("Harga Barang : Rp " + hargaBarang);
        System.out.println("Jumlah Barang: " + jumlahBarang);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Harga  : Rp " + totalHarga);
        System.out.println("===================");
    }

    public static void main(String[] args) {
 
        Kasir transaksi1 = new Kasir(25000);
        transaksi1.tampilkanStruk();

        Kasir transaksi2 = new Kasir(15000, 3);
        transaksi2.tampilkanStruk();

        Kasir transaksi3 = new Kasir(50000, 2, 20);
        transaksi3.tampilkanStruk();
    }
}
package Pertemuan8;

class BarisAngka {
    int[] angka;

    public BarisAngka(int[] angka) {
        this.angka = angka;
    }
}

public class BarisanAngka {
    public static void isiBarisan(BarisAngka container, int awal) {
        int nilaiSaatIni = awal;
        for (int i = 0; i < container.angka.length; i++) {
            container.angka[i] = nilaiSaatIni;
            nilaiSaatIni *= 2;
        }
    }

    public static void main(String[] args) {
        BarisAngka barisan = new BarisAngka(new int[5]);
        isiBarisan(barisan, 6);

        System.out.print("Barisan angka: {");
        for (int i = 0; i < barisan.angka.length; i++) {
            System.out.print(barisan.angka[i]);
            if (i < barisan.angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}


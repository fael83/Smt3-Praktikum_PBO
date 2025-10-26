package Assignment;

public class Elektronik {
    String merk;
    double price;
    int garansi;

    public Elektronik() {
        System.out.println("Objek Class Elektronik dibuat");
    }

    public Elektronik(String merk, double price, int garansi) {
        this.merk = merk;
        this.price = price;
        this.garansi = garansi;
        System.out.println("Objek Class Elektronik dibuat dengan parameter");
    }

    public void getInfo() {
        System.out.println("Merk    : " + merk);
        System.out.println("Price   : Rp" + price);
        System.out.println("Garansi : " + garansi + " tahun");
    }
}

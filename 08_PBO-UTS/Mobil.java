public class Mobil extends Kendaraan{
    public Mobil(String noPlat, String merk, int tahun) {
        super(noPlat, merk, tahun);
    }

    public double hitungBiayaServis() {
        return 500000;
    }

    public void displayInfo() {
    super.displayInfo();
    System.out.println("Jenis: Mobil");
    }
}

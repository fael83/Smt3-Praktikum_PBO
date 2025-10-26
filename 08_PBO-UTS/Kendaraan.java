public class Kendaraan {
    private String noPlat, merk;
    private int tahun;

    public Kendaraan(String noPlat, String merk, int tahun) {
    this.noPlat = noPlat;
    this.merk = merk;
    this.tahun = tahun;
    }

    public String getnoPlat() { return noPlat; }
    public void setnoPlat(String noPlat) { this.noPlat = noPlat; }

    public String getMerk() {return merk; }
    public void setMerk(String merk) { this.merk = merk; }

    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }

    public double hitungBiayaServis() {
        return 0;
    }

    public double hitungBiayaServis(boolean includeCuci) {
        double biaya = hitungBiayaServis();
        if (includeCuci) biaya += 50000; 
        return biaya;
    }

    public void displayInfo() {
    System.out.println("No Plat: " + noPlat);
    System.out.println("Merk: " + merk);
    System.out.println("Tahun: " + tahun);
    }   
}

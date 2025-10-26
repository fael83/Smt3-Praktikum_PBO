class Motor extends Kendaraan {
    public Motor(String noPlat, String merk, int tahun) {
        super(noPlat, merk, tahun);
    }

    public double hitungBiayaServis() {
        return 250000;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jenis: Motor");
    }
}
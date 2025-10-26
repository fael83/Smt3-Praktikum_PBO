public class Bengkel {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil("N 1234 AB", "Toyota", 2020);
        Kendaraan motor = new Motor("N 5678 XY", "Honda", 2022);

        System.out.println("=== Data Servis Bengkel Maju Jaya ===");
        mobil.displayInfo();
        System.out.println("BIaya Servis: Rp" + (int) mobil.hitungBiayaServis());
        System.out.println("Biaya Servis + Cuci: Rp" + (int)mobil.hitungBiayaServis(true));
        System.out.println();

        motor.displayInfo();
        System.out.println("Biaya Servis: Rp" + (int)motor.hitungBiayaServis());
        System.out.println("Biaya Servis + Cuci: Rp" + (int)motor.hitungBiayaServis(true));
    }
}

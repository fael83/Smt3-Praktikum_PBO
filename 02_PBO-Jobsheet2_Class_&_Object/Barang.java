public class Barang {
    public String kode, nama;
    public double hargaKotor, diskon;

    public double getHargaBersih(){
        return hargaKotor - (diskon * hargaKotor);
    }

    public void displayInfo(){
        System.out.println("Kode        : " + kode);
        System.out.println("Nama        : " + nama);
        System.err.println("hargaKotor  : " + hargaKotor);
        System.out.println("Diskon      : " + diskon);
        System.out.println("Harga Bersih: " + getHargaBersih());
    }
}

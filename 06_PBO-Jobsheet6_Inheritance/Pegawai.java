public class Pegawai {
    public String nip, nama;
    public double gaji;

    // constructor tanpa parameter
    public Pegawai(){
        System.out.println("Objek dari class Pegawai dibuat");
    }

    // constructor berparameter
    public Pegawai(String nip, String nama, double gaji){
        this.nip=nip;
        this.nama=nama;
        this.gaji=gaji;
        System.out.println("Objek dari class Pegawai dibuat dengan parameter");
    }

    public String getInfo(){
        String info = "";
        info += "NIP        : " + nip + "\n";
        info += "Nama       : " + nama + "\n";
        info += "Gaji       : " + gaji + "\n";

        return info;
    }
}
public class Dosen extends Pegawai{
    public String nidn;

    // constructor tanpa parameter
    public Dosen(){
        super();
        System.out.println("Objek class dosen dibuat");
    }

    // constructor berparameter
    public Dosen(String nip, String nama, double gaji, String nidn){
        super(nip, nama, gaji);
        this.nidn = nidn;
        System.out.println("Objek class dosen dibuat dengan parameter");
    }

    public String getAllInfo(){
        return super.getInfo() + "\nNIDN: " + nidn;
    }
}

package Assignment;
public class Buku {
    private String judul, penulis, kodeBuku;

    public Buku(String judul, String penulis, String kodeBuku){
        this.judul = judul;
        this.penulis = penulis;
        this.kodeBuku = kodeBuku;
    }

    public String getJudul(){
        return judul;
    }

    public void setJudul(String judul){
        this.judul = judul;
    }

    public String getPenulis(){
        return penulis;
    }

    public void setPenulis(String penulis){
        this.penulis = penulis;
    }

    public String getKodeBuku(){
        return kodeBuku;
    }

    public void setKodeBuku(String kodeBuku){
        this.kodeBuku = kodeBuku;
    }

    public void tampilkanInfo(){
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Kode Buku   : " + kodeBuku);
    }
}

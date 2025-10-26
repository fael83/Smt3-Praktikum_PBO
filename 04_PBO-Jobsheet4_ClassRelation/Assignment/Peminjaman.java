package Assignment;

public class Peminjaman {
    private Buku buku;
    private String tanggalPinjam, tanggalKembali;

    public Peminjaman(Buku buku, String tanggalPinjam, String tanggalKembali){
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    public Buku getBuku(){
        return buku;
    }

    public void setBuku(Buku buku){
        this.buku = buku;
    }

    public String getTanggalPinjam(){
        return tanggalPinjam;
    }

    public void setTanggalPinjam(String tanggalPinjam){
        this.tanggalPinjam = tanggalPinjam;
    }

    public String getTanggalKembali(){
        return tanggalKembali;
    }

    public void setTanggalKembali(){
        this.tanggalKembali = tanggalKembali;
    }

    public void tampilkanDetail(){
        System.out.println("Tanggal Pinjam  : " + tanggalPinjam);
        System.out.println("Tanggal Kembali : " + tanggalKembali);
        buku.tampilkanInfo();
    }
}

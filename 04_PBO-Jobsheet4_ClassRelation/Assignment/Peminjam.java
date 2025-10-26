package Assignment;
import java.util.ArrayList;
public class Peminjam {
    private String nama, nim;
    private ArrayList<Peminjaman> daftarPeminjaman;

    public Peminjam(String nama, String nim){
        this.nama = nama;
        this.nim = nim;
        this.daftarPeminjaman = new ArrayList<Peminjaman>();
    }

    public String getNama(){
        return nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getNim(){
        return nim;
    }

    public void setNim(String nim){
        this.nim = nim;
    }

    public void pinjamBuku(Buku buku, String tglPinjam, String tglKembali){
        Peminjaman p = new Peminjaman(buku, tglPinjam, tglKembali);
        daftarPeminjaman.add(p);
    }

    public void tampilkanDaftarPeminjaman(){
            System.out.println("Daftar Peminjaman untuk " + nama);
        if (!daftarPeminjaman.isEmpty()) {
            for(Peminjaman p : daftarPeminjaman){
                System.out.println("=================================");
                p.tampilkanDetail();
            }
            System.out.println();
        } else {
            System.out.println("Belum ada daftar peminjaman buku.");
        }     
    }
}

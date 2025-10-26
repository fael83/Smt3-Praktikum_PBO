public class Anggota {
    private String nomorKTP, nama;
    private int limitPinjaman;
    int pinjam, angsur;

    public Anggota(String nomorKTP, String nama, int limitPinjaman){
        this.nomorKTP=nomorKTP;
        this.nama=nama;
        this.limitPinjaman=limitPinjaman;
    }

    public void setNama(String nama){
        this.nama=nama;
    }

    public String getNama(){
        return nama;
    }

    public void setNomorKTP(String nomorKTP){
        this.nomorKTP=nomorKTP;
    }

    public String getNomorKTP(){
        return nomorKTP;
    }

    public void setJumlahPinjaman(int pinjam){
        this.pinjam=pinjam;
    }

    public int getJumlahPinjaman(){
        return pinjam;
    }

    public void setLimitPinjaman(int limitPinjaman){
        this.limitPinjaman=limitPinjaman;
    }

    public int getLimitPinjaman(){
        return limitPinjaman;
    }

    public int pinjam(int jumlahPinjam){
        if (this.pinjam + jumlahPinjam > limitPinjaman) {
            System.out.println("Maaf, jumlah pinjaman melebihi limit.");
            pinjam = 0;
        } else {
            this.pinjam += jumlahPinjam;
        }
        return this.pinjam;
    }

    public int angsur(int angsur){
        int minimalAngsur = (int) (0.10*pinjam);
        if (angsur < minimalAngsur) {
            System.out.println("Maaf, angsuran harus 10% dari jumlah pinjaman!.");
        } else {
            this.pinjam -= angsur;
            if (this.pinjam < 0) {
                this.pinjam = 0;
        }
        }
        return this.pinjam;
    }
}

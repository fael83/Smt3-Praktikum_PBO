package Assignment;
public class BukuDemo {
    public static void main(String[] args) {
        Buku buku1 = new Buku("PBO", "Endah", "12345");
        Buku buku2 = new Buku("Web", "Zawaruddin", "67890");
        Buku buku3 = new Buku("Basis Data", "YWS", "34567");

        Peminjam peminjam1 = new Peminjam("Rafael", "01010101");
        peminjam1.pinjamBuku(buku3, "19-09-2025", "23-09-2025");
        peminjam1.pinjamBuku(buku2, "20-10-2024", "25-10-2024");

        peminjam1.tampilkanDaftarPeminjaman();

        Peminjam peminjam2 = new Peminjam("Akmal", "22334455");
        peminjam2.tampilkanDaftarPeminjaman();
    }
}

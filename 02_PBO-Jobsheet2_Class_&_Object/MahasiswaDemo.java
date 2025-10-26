public class MahasiswaDemo {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa();
        m1.nim="02342";
        m1.nama="Yansy Ayuningtyas";
        m1.alamat="Nias, Sumatera Utara";
        m1.kelas="2A";

        m1.displayBiodata();

        Mahasiswa m2 = new Mahasiswa();
        m2.nim="24410";
        m2.nama="Rafael Abrari";
        m2.alamat="Lamongan, Jawa Timur";
        m2.kelas="2G";
        m2.displayBiodata();

        Mahasiswa m3 = new Mahasiswa();
        m3.nim="70700";
        m3.nama="Chelsea Maulina";
        m3.alamat="Malang, Jawa Timur";
        m3.kelas="2D";
        m3.displayBiodata();
        }
}

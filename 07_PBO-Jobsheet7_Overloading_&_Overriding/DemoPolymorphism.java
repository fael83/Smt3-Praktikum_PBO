public class DemoPolymorphism {
    public static void main(String[] args) {
        Manusia manusia; 

        manusia = new Dosen(); 
        manusia.bernafas();
        manusia.makan();

        System.out.println("----------------------");

        manusia = new Mahasiswa(); 
        manusia.bernafas();
        manusia.makan(); 
    }
}

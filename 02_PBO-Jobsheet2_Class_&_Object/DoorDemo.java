public class DoorDemo {
    public static void main(String[] args) {
        Door door1 = new Door("Merah", "Kayu", "Geser", true);
        Door door2 = new Door("Biru", "Besi", "Putar", false);

        System.out.println("=== Kondisi Awal ===");
        door1.open();
        door2.open();

        door1.setColor("Hijau");
        door1.setLocked(false);  

        door2.setMaterial("Aluminium");
        door2.setLocked(true); 

        System.out.println("\n=== Setelah Update Atribut ===");
        door1.open();
        door2.open();

        door1.close();
        door1.lock();
        door2.unlock();
        door2.open();
    }
}

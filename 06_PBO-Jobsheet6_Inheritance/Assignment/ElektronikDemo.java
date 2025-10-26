package Assignment;

public class ElektronikDemo {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("Asus", 15000000, 2, "Intel i7", 16);
        laptop1.printInfo();

        System.out.println();

        Handphone hp1 = new Handphone();
        hp1.merk = "Samsung";
        hp1.price = 10000000;
        hp1.garansi = 1;
        hp1.camera = 108;
        hp1.battery = 5000;
        hp1.printInfo();

        System.out.println("\nSetelah mengubah atribut:");

        laptop1.merk = "Lenovo";
        laptop1.ram = 32;
        hp1.battery = 6000;

        laptop1.printInfo();
        System.out.println();
        hp1.printInfo();
    }
}

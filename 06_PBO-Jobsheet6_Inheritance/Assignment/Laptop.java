package Assignment;

public class Laptop extends Elektronik {
    String processor;
    int ram;

    public Laptop() {
        super();
        System.out.println("Objek Class Laptop dibuat");
    }

    public Laptop(String merk, double price, int garansi, String processor, int ram) {
        super(merk, price, garansi); 
        this.processor = processor;
        this.ram = ram;
        System.out.println("Objek Class Laptop dibuat dengan parameter");
    }

    public void printInfo() {
        super.getInfo();
        System.out.println("Processor: " + processor);
        System.out.println("RAM      : " + ram + " GB");
    }
}

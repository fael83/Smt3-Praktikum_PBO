package Assignment;

public class Handphone extends Elektronik {
    int camera;
    int battery;

    public Handphone() {
        super();
        System.out.println("Objek Class Handphone dibuat");
    }

    public Handphone(String merk, double price, int garansi, int camera, int battery) {
        super(merk, price, garansi);
        this.camera = camera;
        this.battery = battery;
        System.out.println("Objek Class Handphone dibuat dengan parameter");
    }

    public void printInfo() {
        super.getInfo();
        System.out.println("Camera   : " + camera + " MP");
        System.out.println("Battery  : " + battery + " mAh");
    }
}

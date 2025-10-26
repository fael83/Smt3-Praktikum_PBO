public class DemoSquare {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle();
        rectangle1.panjang = 3;
        rectangle1.wide = 3;
        rectangle1.displayInfo();

        System.out.println("Luas area       = " + rectangle1.getArea());
        System.out.println("Luas Keliling   = " + rectangle1.getCircumference());
    }
}

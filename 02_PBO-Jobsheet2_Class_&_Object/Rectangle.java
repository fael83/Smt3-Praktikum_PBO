public class Rectangle {
    public int panjang, wide;

    public void displayInfo(){
        System.out.println("Long    : " + panjang);
        System.out.println("Wide    : " + wide);
    }

    public int getArea(){
        int area= panjang * wide;
        return area;
    }

    public int getCircumference(){
        int circumference = (panjang * 2) + (wide * 2);
        return circumference;
    }
}

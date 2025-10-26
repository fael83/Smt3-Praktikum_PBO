import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan angka pertama: ");
        double angka1 = sc.nextDouble();

        System.out.print("Masukkan operator: ");
        String operator =sc.next();
        sc.nextLine();
        
        System.out.print("Masukkan angka kedua: ");
        double angka2 = sc.nextDouble();

        double hasil = 0;
        if (operator.equalsIgnoreCase("+")) {
            hasil = angka1 + angka2;
        } else if (operator.equalsIgnoreCase("*")) {
            hasil = angka1 * angka2;
        } else if (operator.equalsIgnoreCase("-")) {
            hasil = angka1 - angka2;
        } else if (operator.equalsIgnoreCase("/")) {
            if (angka2 != 0) {
            hasil = angka1 / angka2;
            } else {
                System.out.println("Pembagian tidak bisa dengan 0");
            }
        }
        else {
            System.out.println("gagal");
        }

        System.out.println("Hasil= " + hasil);
    }
}
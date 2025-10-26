package Tugas;

public class Main {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment(250000, "1234-5678-9012", "Rafael Abrari");
        p1.displayPlaymentInfo();
        p1.processPayment();

        Payment p2 = new EWalletPayment(300000, "RA112233", "Gopay");
        p2.displayPlaymentInfo();
        p2.processPayment();
    }
}

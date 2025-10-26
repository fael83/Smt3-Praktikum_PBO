package Tugas;

public abstract class Payment {
    private double amount;

    public Payment(double amount){
        this.amount = amount;
    }

    public void displayPlaymentInfo(){
        System.out.println("Total pembayaran: Rp" + amount);
    }

    public abstract void processPayment();
}

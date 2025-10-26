package Tugas;

public class CreditCardPayment extends Payment{
    private String cardNumber, cardHolderName;

    public CreditCardPayment(double amount, String cardNumber, String cardHolderName) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void processPayment() {
        System.out.println("Memproses pembayaran kartu kredit untuk " + cardHolderName);
    }
    
}

package Tugas;

public class EWalletPayment extends Payment {
    private String walletID, providerName;

    public EWalletPayment(double amount, String walletID, String providerName) {
        super(amount);
        this.walletID = walletID;
        this.providerName = providerName;
    }

    @Override
    public void processPayment() {
       System.out.println("Memproses pembayaran melalui " + providerName + "(ID: " + walletID + ")");
    }
    
}

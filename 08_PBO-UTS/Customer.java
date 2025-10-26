public class Customer extends User{
    private boolean verificationStatus = false;

    public Customer(UserProfile profile) {
        super(profile);
    }

    public boolean getVerificationStatus() {
        return verificationStatus;
    }

    public void applyVerification(String doc) {
        System.out.println("Mengajukan verifikasi dengan dokumen: " + doc);
        verificationStatus = true;
    }
}

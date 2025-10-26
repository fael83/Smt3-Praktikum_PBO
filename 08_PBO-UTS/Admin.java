public class Admin extends User{
    public Admin(UserProfile profile) {
        super(profile);
    }

    public void updateVehicleDetails(int vehicleId) {
        System.out.println("Detail kendaraan ID " + vehicleId + " diperbarui oleh admin.");
    }

    public void addVehicle() {
        System.out.println("Kendaraan baru berhasil ditambahkan.");
    }

    public void retrieveComplain() {
        System.out.println("Menampilkan daftar keluhan pelanggan...");
    }

    public void verifyUser(Customer c) {
        if (!c.getVerificationStatus()) {
            System.out.println("Memverifikasi user: " + c.profile.getName());
        } else {
            System.out.println("User sudah terverifikasi.");
        }
    }
}

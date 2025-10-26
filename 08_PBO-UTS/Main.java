public class Main {
    public static void main(String[] args) {
        UserProfile custProfile = new UserProfile(101, "12345", "Rina", 21, "rina@mail.com", "doc1.pdf");
        Customer c = new Customer(custProfile);

        UserProfile adminProfile = new UserProfile(1, "admin", "Admin Utama", 35, "admin@bengkel.com", "docA.pdf");
        Admin a = new Admin(adminProfile);

        c.logIn(101, "12345");
        c.applyVerification("ktp.jpg");
        a.verifyUser(c);
        a.addVehicle();
        a.retrieveComplain();
        c.logOut();
    }
}

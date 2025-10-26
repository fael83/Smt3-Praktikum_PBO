public class User {
    protected UserProfile profile;

    public User(UserProfile profile) {
        this.profile = profile;
    }

    public boolean logIn(int userId, String password) {
        if (profile.getUserId() == userId && profile.getPassword().equals(password)) {
            System.out.println("Login berhasil untuk user: " + profile.getName());
            return true;
        }
        System.out.println("Login gagal!");
        return false;
    }

    public void recoverPassword() {
        System.out.println("Email reset password dikirim ke " + profile.getEmail());
    }

    public void logOut() {
        System.out.println("Logout berhasil!");
    } 
}

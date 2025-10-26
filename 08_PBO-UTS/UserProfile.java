public class UserProfile {

    private int user_id, age;
    private String password, name, email_id, doc;

    public UserProfile(int user_id, String password, String name, int age, String email_id, String doc) {
        this.user_id = user_id;
        this.password = password;
        this.name = name;
        this.age = age;
        this.email_id = email_id;
        this.doc = doc;
    }

    public int getUserId(){
        return user_id;
    }

    public String getPassword(){
        return password;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return email_id;
    }

    public void editProfile(String name, int age, String email){
        this.name = name;
        this.age = age;
        email_id = email;
    }

    public void showDocument(){
        System.out.println("Dokumen User: " + doc);
    }
}
public class AbstractClassDemo {
    public static void main(String[] args) {
        Ular ular1 = new Ular(true, 100, "Tikus", "Hutan");
        ular1.cetakInfo();
        ular1.bergerak();
        ular1.bernapas();   

        Lebah lebah1 = new Lebah("Ratu", 0.05, "Nextar", "Hutan");
        lebah1.cetakInfo();
        lebah1.bergerak();
        lebah1.bernapas();
    }
}

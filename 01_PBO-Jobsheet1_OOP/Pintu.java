public class Pintu {
    public static void openDoor(String color, String material, boolean isLocked) {
        if (!isLocked) {
            System.out.println("Pintu warna " + color + " dari bahan " + material + " berhasil dibuka.");
        } else {
            System.out.println("Pintu warna " + color + " dari bahan " + material + " tidak bisa dibuka karena terkunci.");
        }
    }

    public static void lockDoor(String color, boolean isLocked) {
        if (isLocked) {
            System.out.println("Pintu warna " + color + " sudah terkunci.");
        } else {
            System.out.println("Pintu warna " + color + " sekarang dikunci.");
        }
    }

    public static void main(String[] args) {
        String color1 = "Merah";     
        String material1 = "Kayu";       
        boolean locked1 = false;

        String color2 = "Biru";      
        String material2 = "Besi";       
        boolean locked2 = true;
        
        String color3 = "Hijau";     
        String material3 = "Aluminium";  
        boolean locked3 = false;

        String color4 = "Kuning";    
        String material4 = "Kayu";       
        boolean locked4 = true;

        String color5 = "Coklat";    
        String material5 = "Besi";       
        boolean locked5 = false;

        String color6 = "Hitam";     
        String material6 = "Kayu";       
        boolean locked6 = true;

        String color7 = "Putih";     
        String material7 = "Aluminium";  
        boolean locked7 = false;

        String color8 = "Abu-abu";   
        String material8 = "Besi";       
        boolean locked8 = true;

        String color9 = "Emas";      
        String material9 = "Kayu";       
        boolean locked9 = false;

        String color10 = "Perak";    
        String material10 = "Aluminium"; 
        boolean locked10 = true;

        String[] colors = {color1, color2, color3, color4, color5,
                           color6, color7, color8, color9, color10};
        String[] materials = {material1, material2, material3, material4, material5,
                              material6, material7, material8, material9, material10};
        boolean[] locked = {locked1, locked2, locked3, locked4, locked5,
                            locked6, locked7, locked8, locked9, locked10};

        for (int i = 0; i < 10; i++) {
            System.out.println("Pintu ke-" + (i + 1));
            openDoor(colors[i], materials[i], locked[i]);
            lockDoor(colors[i], locked[i]);
            if (i<9) {
                System.out.println();
            }
        }
    }
}

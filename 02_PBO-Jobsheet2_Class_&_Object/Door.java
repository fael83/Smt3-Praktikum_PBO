class Door {
    private String color;
    private String material;
    private String type;
    private boolean isLocked;

    public Door(String color, String material, String type, boolean isLocked) {
        this.color = color;
        this.material = material;
        this.type = type;
        this.isLocked = isLocked;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public boolean isLocked() {
        return isLocked;
    }
    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public void open() {
        if (!isLocked) {
            System.out.println("Pintu warna " + color + " berhasil dibuka.");
        } else {
            System.out.println("Pintu warna " + color + " tidak bisa dibuka karena terkunci.");
        }
    }

    public void close() {
        System.out.println("Pintu warna " + color + " ditutup.");
    }

    public void lock() {
        if (!isLocked) {
            isLocked = true;
            System.out.println("Pintu warna " + color + " sekarang terkunci.");
        } else {
            System.out.println("Pintu warna " + color + " sudah terkunci.");
        }
    }

    public void unlock() {
        if (isLocked) {
            isLocked = false;
            System.out.println("Pintu warna " + color + " sudah dibuka kuncinya.");
        } else {
            System.out.println("Pintu warna " + color + " memang sudah tidak terkunci.");
        }
    }
}

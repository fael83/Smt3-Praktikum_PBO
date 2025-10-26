public class Segitiga {
    private int sudut;

    public int totalSudut(int sudutA){
        return sudut = 180 - sudutA;
    }

    public int totalSudut(int sudutA, int sudutB){
        return sudut = 180 - (sudutA + sudutB);
    }

    public int keliling(int sisiA, int sisiB, int sisiC){
        return sisiA + sisiB + sisiC;
    }

    public double keliling(int sisiA, int sisiB){
        double sisiC = Math.sqrt((sisiA * sisiA) + (sisiB * sisiB));
        return sisiC;   
    }

     public static void main(String[] args) {
        Segitiga segitiga = new Segitiga();

        System.out.println("Total Sudut (1 sudut): " + segitiga.totalSudut(60));
        System.out.println("Total Sudut (2 sudut): " + segitiga.totalSudut(60, 30));
        System.out.println("Keliling (3 sisi): " + segitiga.keliling(10, 15, 20));
        System.out.println("Sisi miring (2 sisi): " + segitiga.keliling(3, 4));
    }
}

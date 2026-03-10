public class Latihan3 {
    public static void main(String[] args) {
        
        for (int angka = 1; angka <= 50; angka++) {
            
            if (angka % 3 == 0 || angka % 5 == 0) {
                continue;
            }
            
            System.out.print(angka + " ");
        }
        
    }
}
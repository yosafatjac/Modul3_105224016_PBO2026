import java.util.Scanner; 

public class App { 
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    input.useLocale(java.util.Locale.US);

    System.out.println("-- Program Pengecekan Kelayakan Donor Darah --");
    System.out.print("Masukkan Usia (tahun)         : ");
    int usia = input.nextInt();

    System.out.print("Masukkan Berat Badan (kg)     : ");
    float beratBadan = input.nextFloat();

    System.out.print("Masukkan Kadar Hemoglobin     : ");
    float hemoglobin = input.nextFloat();

    System.out.println("\n--- Hasil Evaluasi ---");

       
        if (usia >= 19) {
            
        if (beratBadan >= 57.0f) {
                
        if (hemoglobin >= 13.5f) {
                    
    System.out.println("Status: Diterima");
    System.out.println("Selamat, Anda memenuhi semua kriteria untuk menjadi donor darah.");
               
    } else {
                   
    System.out.println("Status: Ditolak");
    System.out.println("Alasan spesifik: Kadar Hemoglobin Anda (" + hemoglobin + ") kurang dari batas minimum 13.5.");
              
      }
                
     } else {
             
    System.out.println("Status: Ditolak");
    System.out.println("Alasan spesifik: Berat badan Anda (" + beratBadan + " kg) kurang dari batas minimum 57 kg.");
           
    }
            
    } else {
           
    System.out.println("Status: Ditolak");
    System.out.println("Alasan spesifik: Usia Anda (" + usia + " tahun) belum memenuhi syarat minimum 19 tahun.");
       
    }

        input.close();
    }
}
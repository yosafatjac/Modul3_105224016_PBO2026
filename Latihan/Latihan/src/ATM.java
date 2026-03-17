import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 50000.0; // Saldo awal Rp 50.000
        boolean running = true;

        while (running) {
            System.out.println("=== MENU ATM ===");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Saldo Anda: Rp " + saldo);
                    break;
                case 2:
                    System.out.print("Masukkan jumlah setoran: Rp ");
                    double setor = sc.nextDouble();
                    saldo += setor;
                    System.out.println("Setor berhasil. Saldo sekarang: Rp " + saldo);
                    break;
                case 3:
                    System.out.print("Masukkan jumlah penarikan: Rp ");
                    double tarik = sc.nextDouble();
                    if (tarik <= saldo) {
                        saldo -= tarik;
                        System.out.println("Tarik berhasil. Saldo sekarang: Rp " + saldo);
                    } else {
                        System.out.println("Saldo tidak cukup!");
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();
        }
        sc.close();
    }
}
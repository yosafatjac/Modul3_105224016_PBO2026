import java.util.Scanner;

public class KioskSoundFest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int stokVip = 5;
        int stokFestival = 25;
        int stokTribune = 35;

        int hargaVip = 1500000;
        int hargaFestival = 800000;
        int hargaTribune = 500000;

        int minUsiaVip = 18;
        int minUsiaFestival = 15;
        int minUsiaTribune = 0;

        while (true) {
          
            System.out.println("\nKiosK Tiket Universitas Pertamina SoundFest\n");
            System.out.println("1. VIP (Stok: " + stokVip + ") - Rp 1.500.000");
            System.out.println("2. Festival (Stok: " + stokFestival + ") - Rp 800.000");
            System.out.println("3. Tribune (Stok: " + stokTribune + ") - Rp 500.000");
            System.out.println("4. Matikan Mesin");
            
            System.out.print("\nPilih menu 1-4: ");
            int pilihan = input.nextInt();

           
            if (pilihan == 4) {
                System.out.println("Mematikan mesin Kiosk...");
                break;
            }

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak valid. Silakan pilih 1-3.");
                continue;
            }

            System.out.print("Masukkan jumlah tiket yang ingin dibeli: ");
            int jumlahTiket = input.nextInt();

            
            String namaTiket = "";
            int stokTersedia = 0, hargaSatuan = 0, syaratUsia = 0;

            if (pilihan == 1) {
                namaTiket = "VIP";
                stokTersedia = stokVip;
                hargaSatuan = hargaVip;
                syaratUsia = minUsiaVip;
            } else if (pilihan == 2) {
                namaTiket = "Festival";
                stokTersedia = stokFestival;
                hargaSatuan = hargaFestival;
                syaratUsia = minUsiaFestival;
            } else if (pilihan == 3) {
                namaTiket = "Tribune";
                stokTersedia = stokTribune;
                hargaSatuan = hargaTribune;
                syaratUsia = minUsiaTribune;
            }

            if (jumlahTiket > stokTersedia) {
                System.out.println("Error: Stok tidak mencukupi! Transaksi dibatalkan.");
                continue;
            }

            int tiketBerhasil = 0;
            int totalTagihan = 0;
            boolean batalDarurat = false;

            for (int i = 1; i <= jumlahTiket; i++) {
                int usia;
                
                while (true) {
                    System.out.print("Masukkan usia untuk Tiket ke-" + i + " (ketik -1 untuk batal): ");
                    usia = input.nextInt();

                    if (usia == -1) {
                        batalDarurat = true;
                        break;
                    }

                    if (usia <= 0 || usia >= 150) {
                        System.out.println("Usia tidak logis. Silakan masukkan kembali.");
                    } else {
                        break; 
                    }
                }

                if (batalDarurat) {
                    System.out.println("Batal Darurat! Pesanan dihentikan dan kembali ke Menu Utama.");
                    break;
                }

                if (usia >= syaratUsia) {
                    System.out.println("--> Tiket ke-" + i + " berhasil diverifikasi.");
                    tiketBerhasil++;
                    totalTagihan += hargaSatuan;

                    if (pilihan == 1) stokVip--;
                    else if (pilihan == 2) stokFestival--;
                    else if (pilihan == 3) stokTribune--;
                } else {
                    System.out.println("--> Tiket ke-" + i + " gagal! Usia minimal untuk " + namaTiket + " adalah " + syaratUsia + " tahun.");
                }
            }

            if (!batalDarurat) {
                System.out.println("\nNota Akhir\n");

                if (tiketBerhasil > 0) {
                    System.out.println("Berhasil diproses: " + tiketBerhasil + " tiket " + namaTiket);
                    System.out.println("Total tagihan: Rp " + totalTagihan);
                } else {
                    System.out.println("Tidak ada tiket yang berhasil diproses.");
                }
            }
        }
        
        input.close();
    }
}
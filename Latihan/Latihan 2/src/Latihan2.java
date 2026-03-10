import java.util.Scanner;

public class Latihan2 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);

int percobaan = 1;
    
    while (percobaan <= 3) {

System.out.print("Masukkan PIN: ");
String pin = input.next();
    
    if (pin.equals("123456")) {
System.out.println("Login berhasil!");

    break;
}

    if (percobaan == 3) {
    
System.out.println("Akun diblokir.");

}

percobaan++;

}

}

}
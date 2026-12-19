package LatihanPribadi;
import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Total Belanja: Rp ");
        double totalBelanja = input.nextDouble();

        double diskon = 0;

        if (totalBelanja>= 200000) {
            diskon = totalBelanja*0.15;
            System.out.println("Selamat anda mendapat diskon 15%");
        }
        else if (totalBelanja >= 100000) {
            diskon = totalBelanja*0.5;
            System.out.println("Selamat anda mendapat diskon 5%");
        }
        else {
            diskon = totalBelanja*0;
            System.out.println("Anda tidak mendapat diskon");
        }

        double totalBayar = totalBelanja - diskon;

        System.out.println("Potongan diskon : Rp" + diskon);
        System.out.println("Total Bayar     : Rp" + totalBayar);

        input.close();



    }
}

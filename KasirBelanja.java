package LatihanPribadi;

import java.util.Scanner;

public class KasirBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan total belanja");
        int belanja = input.nextInt();

        System.out.println("Apakah member? (ya/tidak)");
        String isMember = input.next();

        double Diskon = 0;

        if (belanja >= 500000 && isMember.equalsIgnoreCase("ya")){
            Diskon = 0.20;
            System.out.println( "Diskon = 20 %");
        } else if (belanja >= 500000 && !isMember.equalsIgnoreCase("ya")){
            Diskon = 0.10;
            System.out.println( "Diskon = 10 %");
        }else if (belanja < 500000 && isMember.equalsIgnoreCase("ya")){
            Diskon = 0.05;
            System.out.println( "Diskon = 5 %");
        } else {
            System.out.println("Diskon = 0 %");
        }

        double nominalDiskon = belanja * Diskon;
        double totalBayar = belanja - nominalDiskon;

        System.out.println("Nominal diskon : Rp " + nominalDiskon);
        System.out.println("Total Bayar : Rp " + totalBayar);


        input.close();
    }
}

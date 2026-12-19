package LatihanPribadi;
import java.util.Scanner;

public class KasirParkir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jenis kendaraan (1=motor; 2=mobil) : ");
        int jenis = input.nextInt();

        System.out.print("Lama parkir (jam) ");
        int lamaParkir = input.nextInt();

        int totalBayar = 0;

        if (jenis == 1) {
            if (lamaParkir <= 2);
            totalBayar = 3000;
        } else {
            totalBayar = 3000 +((lamaParkir - 2) * 1000);

            System.out.println("Kendaraan : motor");
            System.out.println("Total bayar : Rp" + totalBayar);
        }
        if (jenis == 2) {
            if (lamaParkir <= 5000);
            totalBayar = 5000;
        } else {
            totalBayar = 5000 +((lamaParkir - 2) * 2000);

            System.out.println("Kendaraan : Mobil");
            System.out.println(" Total bayar : Rp" + totalBayar);
        }
        input.close();
    }
}

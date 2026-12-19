package LatihanPribadi;

import java.util.Scanner;

public class TahunKabisat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan tahun : ");
        int tahun = input.nextInt();

        if ((tahun % 400 == 0) || (tahun %4 == 0 && tahun %100 !=0)) {
            System.out.println("Tahun Kabisat");
        } else {
            System.out.println("Bukan Tahun Kabisat");
        }
        input.close();
    }
}

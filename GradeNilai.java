package LatihanPribadi;

import java.util.Scanner;

public class GradeNilai {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Masukkan nilai");
    int nilai = input.nextInt();

    if (nilai < 0 || nilai > 100) {
        System.out.println("Tidak Valid");
    } else if (nilai >= 90) {
        System.out.println("Grade A");
    } else if (nilai >= 80) {
        System.out.println("Grade B");
    } else if (nilai >= 70) {
        System.out.println("Grade C");
    } else if (nilai >= 60) {
        System.out.println("Grade D");
    } else {
        System.out.println("Grade E");
    }
    
    input.close();



}
}

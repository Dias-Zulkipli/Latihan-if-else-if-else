package Latihan.percabangan2;

public class BiayaAdminTransfer {
    public static void main(String[] args) {
        int transfer = 150000;

        if (transfer <= 100000) {
            System.out.print("Admin 2000");
        }else if (transfer <=500000) {
            System.out.print("Admin 3000");
        }else if (transfer<=1000000) {
            System.out.print("Admin 5000");
        }else {
            System.out.print("Gratis");
        }
    }
}

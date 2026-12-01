import java.util.Locale;
import java.util.Scanner;

public class KubusLimas28 {
    // b. absen genap
    static int luasPersegi(int s) {
        return s * s;
    }
    static int volumeKubus(int s) {
        return s * s * s;
    }
    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }
    static double volumeLimasPersegi(int s, int t) {
        return (luasPersegi(s) * t) / 3.0;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        int pilihan;

        do {
            System.out.println("\n======== MENU BANGUN RUANG ========");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas persegi panjang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang sisi kubus: ");
                    int sisi1 = scanner.nextInt();
                    System.out.println("Luas Persegi: " + luasPersegi(sisi1));
                    break;
                case 2:
                    System.out.print("Masukkan panjang sisi kubus: ");
                    int sisi2 = scanner.nextInt();
                    System.out.println("Volume Kubus: " + volumeKubus(sisi2));
                    break;
                case 3:
                    System.out.print("Masukkan panjang sisi kubus: ");
                    int sisi3 = scanner.nextInt();
                    System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus(sisi3));
                    break;
                case 4:
                    System.out.print("Masukkan panjang sisi alas limas: ");
                    int sisiAlas = scanner.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    int tinggiLimas = scanner.nextInt();
                    double volumeLimas = volumeLimasPersegi(sisiAlas, tinggiLimas);
                    System.out.println("Volume Limas Segi Empat: " + volumeLimas);
                    break;
                case 0 :
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih menu yang tersedia.");
            }
        } while (pilihan != 0);
        
        scanner.close();
    }
}


    


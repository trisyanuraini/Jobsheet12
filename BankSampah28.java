import java.util.Locale;
import java.util.Scanner;

public class BankSampah28 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + ": ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n===== Data Setoran =====");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int index = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[index]) {
                index = i;
            }
        }
        return index;
    }
    static void main(String[] args) {
      sc.useLocale(Locale.US);

      System.out.print("Masukkan jumlah nasabah: ");
      int n = sc.nextInt();
      
      double[] setoran = inputSetoran(n);
      tampilSetoran(setoran);
      System.out.println("\nTotal setoran: " + totalSetoran(setoran) + " kg");
    
      int idx = nasabahTerbanyak(setoran);
      System.out.println("Nasabah dengan setoran terbanyak: Nasabah ke-" + (idx + 1) + " dengan berat " + setoran[idx] + " kg");
        
      sc.close();
    }
}

import java.util.Scanner;
public class RekapLaundry28 {
    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Masukkan data untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + "(Kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilDta(int[][] data, String[] layanan, String[] hari) {
        System.out.printf("%-15s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-12s", hari[j]);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", layanan[i]);
            for (int j = 0; j <data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPelayanan(int[][] data, int indexLayanan) {
        int total = 0;
        for (int j = 0; j < data[indexLayanan].length; j++) {
            total += data[indexLayanan][j];
        }
        return total;
    }
    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int indexMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPelayanan(data, i) > totalPelayanan(data, indexMax)) {
                indexMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[indexMax] + " (" + totalPelayanan(data, indexMax) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int indexMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total+= data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                indexMax = j;
            }
        }
        return indexMax;
    }
    static void tampilanPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        System.out.println("\n====== Pendapatan per layanan =======");
        for (int i = 0; i < data.length; i++) {
            int pendapatan =  totalPelayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total Pendapatan: Rp" + totalSemua);
    }
    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika saja", "Ekspress"};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];
        int[] harga = {6000, 8000, 5000, 12000};

        inputData(data, layanan, hari);
        System.out.println("\n====== Rekap Berat Cucian (kg) =======");
        tampilDta(data, layanan, hari);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
           System.out.println("Total " + layanan[i] + ": " + totalPelayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, layanan);

        int indexHariTersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[indexHariTersibuk]);
        
        tampilanPendapatan(data, layanan, harga);

        sc.close();
    }
}

import java.util.Scanner;

public class Kafe28{
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung){
        System.out.println("Selamat datang, " + namaPelanggan);

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16){
            System.out.println("Happy Hour! Duskon 20% untuk semua minuman");
        }

        System.out.println("====== MENU RESTO KAFE ======");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan");
    }
    public static int hitungTotalHarga28(int pilihMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihMenu - 1] * banyakItem;        
        return hargaTotal;
    }
    public static int hitungDiskon28(int totalHarga, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = 50;    
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = 30;
        } else {
            System.out.println("Kode promo tidak valid.");
        }

        if (isMember) {
            diskon += totalHarga + 10; 
        }

        return totalHarga * diskon / 100;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isMember = true; 
        Menu("Andi", isMember, 10);

        int totalHarga = 0;

        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (0 untuk keluar): ");
            int pilihMenu = sc.nextInt();

            if (pilihMenu == 0) {
                break;
            }
            if (pilihMenu < 1 || pilihMenu > 6) {
                System.out.println("Menu tidak tersedia.");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            totalHarga += hitungTotalHarga28(pilihMenu, banyakItem);
        }

        System.out.print("Masukkan kode promo (jika ada, ketik '0' jika tidak ada): ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon28(totalHarga, kodePromo, isMember);
        int totalAkhir = totalHarga - diskon;
       
        System.out.print("\nTotal harga untuk pesanan Anda: Rp " + totalHarga);
        System.out.print("\nDiskon: Rp " + diskon);
        System.out.print("\nTotal akhir: Rp " + totalAkhir);
        sc.close();
    }    
}
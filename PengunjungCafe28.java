public class PengunjungCafe28 {
    static int hitungTotalBelanja   (int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    
    public static void main(String[] args) {
        int total1 = hitungTotalBelanja(15000);
        int total2 = hitungTotalBelanja(15000, 20000, 22000);
        int total3 = hitungTotalBelanja(12000, 10000, 18000, 15000, 20000);

        System.out.println("Total belanja 1: Rp " + total1);
        System.out.println("Total belanja 2: Rp " + total2);
        System.out.println("Total belanja 3: Rp " + total3);
    }
}

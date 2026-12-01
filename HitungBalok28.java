import java.util.Scanner;
public class HitungBalok28 {

    static int hitungLuas(int pjg, int lbr) {
        int Luas = pjg * lbr;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int Volume = hitungLuas(a,b) * tinggi;
        return Volume;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang balok: ");
        p = sc.nextInt();

        System.out.print("Masukkan lebar balok: ");
        l = sc.nextInt();

        System.out.print("Masukkan tinggi balok: ");
        t = sc.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas balok: " + L);
        
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok: " + vol);

        sc.close();
    }
}

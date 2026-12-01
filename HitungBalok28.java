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
     static int hitungLuasPermukaan(int p, int l, int t) {
      return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    public static void main(String[] args) {
       
        int lp1 = 2*((4 * 3) + (4 * 5) + (3 * 5));
        int vol1 = 4 * 3 * 5;
        System.out.println("Balok 1: " + lp1 + "," + vol1);

        int lp2 = 2* ((2 * 2) + (6 * 4) + (2 * 4));
        int vol2 = 2 * 2 * 4;
        System.out.println("Balok 2: " + lp2 + "," + vol2);

        int lp3 = 2* ((5 * 4) + (5 * 3) + (4 * 3));
        int vol3 = 5 * 4 * 3;   
        System.out.println("Balok 3: " + lp3 + "," + vol3);

  }
}

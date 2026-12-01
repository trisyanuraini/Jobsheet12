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
       int[][] balok = {{4, 3, 5}, {2, 2, 2}, {6, 5, 4}};

       for (int i = 0; i < balok.length; i++) {
        int p = balok[i][0];
        int l = balok[i][1];
        int t = balok[i][2];

        System.out.println("Balok ke-" + (i + 1)+ "(" + p + " x " + l + " x " + t + ")");
        System.out.println("Luas Permukaan: " + hitungLuasPermukaan(p, l, t));
        System.out.println("Volume: " + hitungVolume(t, p, l));
       }
  }
}

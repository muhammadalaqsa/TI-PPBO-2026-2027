import java.util.Scanner;

public class TokoDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nominal belanja: ");
        double jumlah = sc.nextDouble();

        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new EWallet()   // boleh lebih dari satu object subclass yang sama
        };

        double bersihTerkecil = Double.MAX_VALUE;
        MetodePembayaran terbaik = null;

        for (MetodePembayaran m : daftar) {
            m.prosesPembayaran(jumlah);

            double cashback = 0;
            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.println("Cashback     : " + cashback);
            }

            double totalBersih = jumlah + m.hitungBiayaAdmin(jumlah) - cashback;
            System.out.println("Total bersih : " + totalBersih);
            System.out.println("-----------------------------");

            if (totalBersih < bersihTerkecil) {
                bersihTerkecil = totalBersih;
                terbaik = m;
            }
        }

        System.out.println("Metode paling hemat: " + terbaik.namaMetode
                + " (total bersih " + bersihTerkecil + ")");
    }
}
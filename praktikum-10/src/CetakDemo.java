public class CetakDemo {
    public static void main(String[] args) {
        Cetak[] daftar = {
                new Laporan("Struk Belanja Baju"),
                new Struk("Toko Maju", 75000)
        };

        for (Cetak c : daftar) {
            c.cetak();
            System.out.println();
        }
    }
}
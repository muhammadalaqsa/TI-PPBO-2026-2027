public class TestBangunDatar {
    public static void main(String[] args) {
       BangunDatar [] daftarBangunDatar = {
               new Persegi("Persegi",5),
               new Lingkaran("Lingkaran",7),
               new PersegiPanjang("Persegi Panjang",8,5),
               new Lingkaran("Lingkaran",4),
               new Persegi("Persegi", 15)
       };
        double totalLuas = 0;
        double luasTerbesar = 0;
        BangunDatar bangunTerbesar = null;

        System.out.println("---Sistem Bangun Datar---\n");
       for (BangunDatar bd : daftarBangunDatar) {

           bd.tampilInfo();

           totalLuas += bd.hitungLuas();

           if (bd.hitungKeliling() > luasTerbesar){
               luasTerbesar = bd.hitungLuas();
               bangunTerbesar = bd;
           }
       }
        System.out.println("\n---Total Luas---\n");
        System.out.println("Total Luas: " + totalLuas);


        System.out.println("\n---Bangun dengan luas terbesar---\n");

        if (bangunTerbesar != null) {
            System.out.println("Nama: " + bangunTerbesar.nama);
            System.out.println("Luas: " + bangunTerbesar.hitungLuas());
        }
    }
}

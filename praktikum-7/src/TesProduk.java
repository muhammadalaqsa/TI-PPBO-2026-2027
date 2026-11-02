public class TesProduk {
    public static void main(String[] args){
        Produk p1 = new Produk ("P001", "Mouse", 150000, 15);
        p1.tambahStok(15);
        p1.kurangiStok(7);

        System.out.println("Kode Produk: " + p1.getKodeProduk());
        System.out.println("Nama: "        + p1.getNamaProduk());
        System.out.println("Harga: "       + p1.getHarga());
        System.out.println("Stok: "        + p1.getStok());
    }
}

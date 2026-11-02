public class Produk {
    private String kodeProduk;
    private String namaProduk;
    private double harga;
    private int stok;

    public Produk(String kodeProduk, String namaProduk, double harga, int stok){
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga      = harga;
        this.stok       = stok;
    }

    public String getKodeProduk(){
        return kodeProduk;
    }

    public String getNamaProduk(){
        return namaProduk;
    }

    public double getHarga(){
        return harga;
    }

    public int getStok(){
        return stok;
    }

    public void setKodeProduk(String kodeProduk){
        this.kodeProduk = kodeProduk;
    }

    public void setNamaProduk(String namaProduk){
        this.namaProduk = namaProduk;
    }

    public void setHarga(double harga){
        if(harga >= 0){
            this.harga = harga;
        } else {
            System.out.println("Harga tidak boleh negatif!");
        }
    }

    public void setStok(int stok){
        this.stok = stok;
    }

    public void tambahStok(int jumlah){
        if (jumlah > 0){
            stok += jumlah;
        } else {
            System.out.println("Jumlah harus positif!");
        }
    }

    public void kurangiStok(int jumlah){
        if (jumlah > 0 && jumlah <= stok){
            stok -= jumlah;
        } else {
            System.out.println("Pengurangan stok tidak valid!");
        }
    }
}

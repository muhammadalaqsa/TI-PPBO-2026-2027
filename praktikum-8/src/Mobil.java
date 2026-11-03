public class Mobil extends Kendaraan {
    protected String jumlahPintu;

    public Mobil (String merek, String kecepatanMaks, String jumlahPintu){
        super (merek, kecepatanMaks);
        this.jumlahPintu = jumlahPintu;
    }
}

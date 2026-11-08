public class Mobil extends Kendaraan {
    protected String jumlahPintu;

    public Mobil (String merek, String kecepatanMaks, String jumlahPintu){
        super (merek, kecepatanMaks);
        this.jumlahPintu = jumlahPintu;
    }

    public void tampilkanInfo(){
        System.out.println("Merek: " + merek);
        System.out.println("Kecepatan Maksimal: " + kecepatanMaks);
        System.out.println("Jumlah Pintu: " + jumlahPintu);
    }
}

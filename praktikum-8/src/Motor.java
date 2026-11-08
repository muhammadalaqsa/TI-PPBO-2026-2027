public class Motor extends Kendaraan {
    protected String jenisMotor;

    public Motor (String nama, String kecepatanMaks, String jenisMotor) {
        super (nama, kecepatanMaks);
        this.jenisMotor = jenisMotor;
    }

    public void tampilkanInfo() {
        System.out.println("Merek: " + merek);
        System.out.println("Kecepatan Maksimal: " + kecepatanMaks);
        System.out.println("Jenis Motor: " + jenisMotor);
    }
}

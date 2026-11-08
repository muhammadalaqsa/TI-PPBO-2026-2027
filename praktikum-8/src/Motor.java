public class Motor extends Kendaraan {
    protected String jenisMotor;

    public Motor (String nama, String kecepatanMaks, String jenisMotor) {
        super (nama, kecepatanMaks);
        this.jenisMotor = jenisMotor;
    }
}

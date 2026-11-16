public class Lingkaran extends BangunDatar{
    protected double radius;

    public Lingkaran(String nama, double radius) {
        super (nama);
        this.radius = radius;
    }

    @Override
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }

    @Override
    public double hitungKeliling() {
        return 2 * Math.PI * radius;
    }
}

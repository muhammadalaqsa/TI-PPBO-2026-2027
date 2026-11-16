public class BangunDatar {
    protected String nama;

    public BangunDatar(String nama) {
        this.nama = nama;
    }
    public double hitungLuas() {
        System.out.println(nama + ": ");
        return 0;
    }

    public double hitungKeliling() {
        System.out.println(nama + ": ");
        return 0;
    }

    public void tampilInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Luas: " + hitungLuas());
        System.out.println("Keliling: " + hitungKeliling());
    }
}

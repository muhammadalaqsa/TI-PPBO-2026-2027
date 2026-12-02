public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    public abstract double hitungBiayaAdmin(double jumlah);

    public void prosesPembayaran(double jumlah) {
        double admin = hitungBiayaAdmin(jumlah);
        System.out.println("Metode       : " + namaMetode);
        System.out.println("Jumlah belanja: " + jumlah);
        System.out.println("Biaya admin  : " + admin);
        System.out.println("Total bayar  : " + (jumlah + admin));
    }
}
public class Struk implements Cetak {
    private String namaToko;
    private double total;

    public Struk(String namaToko, double total) {
        this.namaToko = namaToko;
        this.total = total;
    }

    @Override
    public void cetak() {
        System.out.println("=== STRUK ===");
        System.out.println("Toko : " + namaToko);
        System.out.println("Total: Rp" + total);
    }
}
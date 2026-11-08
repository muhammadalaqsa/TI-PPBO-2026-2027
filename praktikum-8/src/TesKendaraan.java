public class TesKendaraan {
    public static void main(String[] args){
        Mobil m1 = new Mobil("Avanza", "180 km", "4 Pintu");
        Motor mt1 = new Motor("Honda Vario", "120km/jam", "Matic");

        System.out.println("===INFORMASI MOBIL===");
        m1.tampilkanInfo();

        System.out.println("\n===INFORMASI MOTOR===");
        mt1.tampilkanInfo();
    }
}

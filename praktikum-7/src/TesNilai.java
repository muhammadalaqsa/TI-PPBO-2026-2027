public class TesNilai {
    public static void main(String[] args){
        Nilai n1 = new Nilai("Naya", 87.0);
        System.out.println("Nama: " + n1.getNama());
        System.out.println("Nilai: " + n1.getNilaiAngka());
        System.out.println("Nilai Huruf: " + n1.getNilaiHuruf());

        Nilai n2 = new Nilai("Clara", 78.0);
        System.out.println("\nNama: " + n2.getNama());
        System.out.println("Nilai: " + n2.getNilaiAngka());
        System.out.println("Nilai Huruf: " + n2.getNilaiHuruf());

        Nilai n3 = new Nilai("Natasha", 83.0);
        System.out.println("\nNama: " + n3.getNama());
        System.out.println("Nilai: " + n3.getNilaiAngka());
        System.out.println("Nilai Huruf: " + n3.getNilaiHuruf());
    }
}

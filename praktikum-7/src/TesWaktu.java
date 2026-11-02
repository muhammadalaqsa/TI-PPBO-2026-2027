public class TesWaktu {
    public static void main(String[] args){
        Waktu w1 = new Waktu(11, 30, 43);
        System.out.println("Jam: " + w1.getJam());
        System.out.println("Menit: " + w1.getMenit());
        System.out.println("Detik: " + w1.getDetik());

        Waktu w2 = new Waktu(17, 30, 78);
        System.out.println("Jam: " + w2.getJam());
        System.out.println("Menit: " + w2.getMenit());
        System.out.println("Detik: " + w2.getDetik());

        Waktu w3 = new Waktu(25, 15, 10);
        System.out.println("Jam: " + w3.getJam());
        System.out.println("Menit: " + w3.getMenit());
        System.out.println("Detik: " + w3.getDetik());

        Waktu w4 = new Waktu(14, 85, 10);
        System.out.println("Jam: " + w4.getJam());
        System.out.println("Menit: " + w4.getMenit());
        System.out.println("Detik: " + w4.getDetik());

    }
}

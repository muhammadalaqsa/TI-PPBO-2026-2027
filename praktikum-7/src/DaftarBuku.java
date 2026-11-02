public class DaftarBuku {
    public static void main(String[] args){
        Buku b1 = new Buku("Funiculi Funicula", "Toshikazu Kawaguchi", "2014");
        System.out.println("Judul: " + b1.getJudul());
        System.out.println("Nama Pengarang: " + b1.getPengarang());
        System.out.println("Tahun Terbit: " + b1.getTahunTerbit());

        Buku b2 = new Buku("Teruslah Bodoh, Jangan Pintar", "Tere Liye", "2024");
        System.out.println("Judul: " + b2.getJudul());
        System.out.println("Nama Pengarang: " + b2.getPengarang());
        System.out.println("Tahun Terbit: " + b2.getTahunTerbit());


    }
}

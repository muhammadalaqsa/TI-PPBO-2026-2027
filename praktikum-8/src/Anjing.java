public class Anjing extends Hewan {
    private String nama;
    public Anjing (String nama) {
        super (nama);
        this.nama = nama;
    }

    public String Suara(){
        return "Guk Guk";
    }

    public void tampilkanSuara(){
        System.out.println(nama + ": " + Suara());
    }
}

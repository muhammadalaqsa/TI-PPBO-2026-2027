public class Kucing extends Hewan {
    private String nama;
    public Kucing (String nama) {
        super(nama);
        this.nama = nama;
    }

    public String Suara(){
        return "Meong Meong";
    }

    public void tampilkanSuara(){
        System.out.println(nama + ": " + Suara());
    }
}

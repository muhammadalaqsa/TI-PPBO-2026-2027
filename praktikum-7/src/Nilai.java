public class Nilai {
    private String nama;
    private double nilaiAngka;
    private char nilaiHuruf;

    public Nilai(){
        nama        = "Belum diisi";
        nilaiAngka  = 0.0;
        nilaiHuruf  = 'E';
    }

    public Nilai (String nama, double nilaiAngka){
        this.nama       = nama;
        this.nilaiAngka = nilaiAngka;
        this.nilaiHuruf = nilaiHuruf;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiAngka() {
        return nilaiAngka;
    }

    public char getNilaiHuruf() {
        if(nilaiAngka >= 85.0 && nilaiAngka <= 100.0){
            return 'A';
        } else if (nilaiAngka >= 75.0) {
            return 'B';
        } else if (nilaiAngka >= 65.0) {
            return 'C';
        } else if (nilaiAngka >= 50.0) {
            return 'D';
        }else {
            return 'E';
        }
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNilaiAngka(double nilaiAngka) {
        if(nilaiAngka >= 0.0 && nilaiAngka <= 100.0){
            this.nilaiAngka = nilaiAngka;
        } else {
            System.out.println("Nilai tidak valid!");
        }
    }
}

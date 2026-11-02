public class RekeningBank {
    private String nomorRekening;
    private String jenisRekening;
    private String pemilik;
    private double saldo;

    public RekeningBank(String nomor, String jenisRekening, String pemilik, double saldoAwal){
        this.nomorRekening = nomor;
        this.jenisRekening = jenisRekening;
        this.pemilik       = pemilik;
        this.saldo         = (saldoAwal >= 0) ? saldoAwal : 0;
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public String getJenisRekening() {
        return jenisRekening;
    }

    public String getPemilik() {
        return pemilik;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setor(double jumlah){
        if(jumlah <= 0) {
            System.out.println("Jumlah setor harus lebih dari 0");
            return;
        }
        saldo += jumlah;
        System.out.println("Setor berhasil. Saldo: " + saldo);
    }

    public void tarik(double jumlah){
        if (jumlah <= 0){
            System.out.println("Jumlah tarik harus lebih dari 0");
        } else if (jumlah > saldo) {
            System.out.println("Saldo tidak mencukupi");
        } else {
            saldo -= jumlah;
            System.out.println("Tarik berhasil. Saldo: " + saldo);
        }
    }

    public void transferKe(RekeningBank tujuan, double jumlah){
        if (jumlah <= 0){
            System.out.println("Jumlah transfer harus lebih dari 0");
        } else if (jumlah > saldo) {
            System.out.println("Saldo anda tidak mencukupi!");
        } else {
            saldo -= jumlah;
            tujuan.saldo += jumlah;
            System.out.println("Transfer berhasil!");
        }

    }

    public void cetakMutasi(){
        System.out.println("===MUTASI REKENING===");
        System.out.println("Nomor Rekening: " + pemilik);
        System.out.println("Jenis Rekening: " + jenisRekening);
        System.out.println("Saldo: "          + saldo);
    }

}

public class BankDemo {
    public static void main(String[] args) {
        RekeningBank r1 = new RekeningBank("001","Tabungan" ,"Budi", 100000);
        RekeningBank r2 = new RekeningBank("002","Tabungan" ,"Evelyn", 250000);

        r1.setor(50000);
        r2.tarik(30000);
        r1.tarik(500000); // seharusnya ditolak, saldo tidak cukup
        r2.setor(-1000);        // seharusnya ditolak, jumlah tidak valid

        System.out.println("\n");

        r1.cetakMutasi();
        System.out.println("\n");
        r2.cetakMutasi();
    }
}

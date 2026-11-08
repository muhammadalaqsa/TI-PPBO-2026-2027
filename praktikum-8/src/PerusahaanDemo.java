public class PerusahaanDemo {
    public static void main(String[] args) {
        Manager mgr = new Manager("Budi", "M001", 8000000, 2000000);
        Staff st = new Staff("Amiya", "002", 4000000, 1000000);
        Direktur drk = new Direktur("Kafka", "003", 15000000, 5000000, 3000000);

        System.out.println("=== DATA MANAGER ===");
        mgr.tampilkanData();
        System.out.println("Tunjangan Jabatan: " + mgr.getTunjanganJabatan());

        System.out.println("\n=== DATA STAFF ===");
        st.tampilkanData();
        System.out.println("Tunjangan Kinerja: " + st.getTunjanganKinerja());

        System.out.println("\n=== DATA DIREKTUR ===");
        drk.tampilkanData();
        System.out.println("Tunjangan Jabatan: " + drk.getTunjanganJabatan());
        System.out.println("Tunjangan Saham: " + drk.getTunjanganSaham());
    }
}

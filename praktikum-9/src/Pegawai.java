public class Pegawai {
        protected String nama;
        protected String nip;
        protected double gajiPokok;

        public Pegawai(String nama, String nip, double gajiPokok) {
            this.nama = nama;
            this.nip = nip;

            if (gajiPokok < 0) {
                System.out.println("Gaji pokok tidak boleh negatif! gaji diatur menjadi 0.");
                this.gajiPokok = 0;
            }else{
                this.gajiPokok = gajiPokok;
            }
        }

        public double hitungGaji() {
            return gajiPokok;
        }

        public void tampilkanData() {
            System.out.println("Nama: " + nama);
            System.out.println("Nip:  " + nip);
            System.out.println("Gaji Pokok: " + gajiPokok);
        }
    }



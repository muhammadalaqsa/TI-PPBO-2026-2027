public class Buku {
        //Latihan 1
        private String judul;
        private String pengarang;
        private String tahunTerbit;

        public Buku() {
            judul = "Belum diisi";
            pengarang = "Belum diisi";
            tahunTerbit = "Belum diisi";
        }

        public Buku(String judul, String pengarang, String tahunTerbit){
            this.judul = judul;
            this.pengarang = pengarang;
            this.tahunTerbit = tahunTerbit;
        }

        public String getJudul (){
            return judul;
        }

        public String getPengarang (){
            return pengarang;
        }

        public String getTahunTerbit(){
            return tahunTerbit;
        }

        //Latihan 2
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public void tampilkanBuku(){
            System.out.println("Judul Buku: " + judul);
            System.out.println("Nama Pengarang: " + pengarang);
            System.out.println("Tahun Terbit: " + tahunTerbit);
        }
    }



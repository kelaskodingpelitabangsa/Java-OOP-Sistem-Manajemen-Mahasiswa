class Mahasiswa {
    // Properti (atribut data) dari objek Mahasiswa
    String nim;
    String nama;
    String jenisKelamin;

    // Konstruktor untuk membuat objek Mahasiswa
    public Mahasiswa(String nim, String nama, String jenisKelamin) {
        this.nim = nim;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
    }

    // Metode (perilaku) dari objek Mahasiswa
    public void lihatDataDiri() {
        System.out.println("NIM           : " + this.nim);
        System.out.println("Nama          : " + this.nama);
        System.out.println("Jenis Kelamin : " + this.jenisKelamin);
    }

    // Metode setter untuk memperbarui nama
    public void setNama(String namaBaru) {
        this.nama = namaBaru;
    }

    // Metode setter untuk memperbarui jenis kelamin
    public void setJenisKelamin(String jenisKelaminBaru) {
        this.jenisKelamin = jenisKelaminBaru;
    }
}
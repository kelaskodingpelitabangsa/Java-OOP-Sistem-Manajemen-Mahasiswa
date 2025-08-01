import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

// Kelas ini mengelola operasi CRUD untuk objek Mahasiswa
class ManajemenMahasiswa {
    private ArrayList<Mahasiswa> daftarMahasiswa;

    public ManajemenMahasiswa() {
        daftarMahasiswa = new ArrayList<>();
    }

    // Menambah mahasiswa baru
    public void tambahMahasiswa(Scanner sc) {
        System.out.println("\n--- Tambah Mahasiswa Baru ---");
        System.out.print("Masukkan NIM Mahasiswa       : ");
        String nim = sc.nextLine();

        // Cek apakah NIM sudah ada
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.nim.equals(nim)) {
                System.out.println("\nError: Mahasiswa dengan NIM " + nim + " sudah ada.");
                System.out.print("\nTekan Enter untuk Melanjutkan...");
                sc.nextLine();
                return;
            }
        }

        System.out.print("Masukkan Nama Mahasiswa      : ");
        String nama = sc.nextLine();
        System.out.print("Masukkan Jenis Kelamin (L/P) : ");
        String jenisKelamin = sc.nextLine();

        Mahasiswa mhsBaru = new Mahasiswa(nim, nama, jenisKelamin);
        daftarMahasiswa.add(mhsBaru);
        System.out.println("\nMahasiswa " + nama + " dengan NIM " + nim + " berhasil ditambahkan.");
        System.out.print("\nTekan Enter untuk Melanjutkan...");
        sc.nextLine();
    }

    // Melihat detail mahasiswa
    public void lihatMahasiswa(Scanner sc) {
        System.out.println("\n--- Lihat Detail Mahasiswa ---");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
        } else {
            System.out.print("Apakah Anda ingin melihat semua mahasiswa (semua/spesifik)? ");
            String pilihan = sc.nextLine().toLowerCase();

            if (pilihan.equals("semua")) {
                System.out.println("\n--- Daftar Semua Mahasiswa ---");
                for (Mahasiswa mhs : daftarMahasiswa) {
                    mhs.lihatDataDiri();
                    System.out.println("--------------------");
                }
            } else if (pilihan.equals("spesifik")) {
                System.out.print("Masukkan NIM Mahasiswa yang ingin dilihat: ");
                String nimCari = sc.nextLine();
                boolean ditemukan = false;
                for (Mahasiswa mhs : daftarMahasiswa) {
                    if (mhs.nim.equals(nimCari)) {
                        System.out.println("\n--- Data Mahasiswa Ditemukan ---");
                        mhs.lihatDataDiri();
                        ditemukan = true;
                        break;
                    }
                }
                if (!ditemukan) {
                    System.out.println("\nMahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
                }
            } else {
                System.out.println("Pilihan tidak valid. Silakan masukkan 'semua' atau 'spesifik'.");
            }
        }
        System.out.print("\nTekan Enter untuk Melanjutkan...");
        sc.nextLine();
    }

    // Menghapus mahasiswa
    public void hapusMahasiswa(Scanner sc) {
        System.out.println("\n--- Hapus Mahasiswa ---");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa untuk dihapus.");
            System.out.print("\nTekan Enter untuk Melanjutkan...");
            sc.nextLine();
            return;
        }

        System.out.print("Masukkan NIM Mahasiswa yang ingin dihapus: ");
        String nimHapus = sc.nextLine();
        boolean dihapus = false;
        Iterator<Mahasiswa> iterator = daftarMahasiswa.iterator();
        while (iterator.hasNext()) {
            Mahasiswa mhs = iterator.next();
            if (mhs.nim.equals(nimHapus)) {
                iterator.remove();
                System.out.println("\nMahasiswa dengan NIM " + nimHapus + " berhasil dihapus.");
                dihapus = true;
                break;
            }
        }
        if (!dihapus) {
            System.out.println("\nMahasiswa dengan NIM " + nimHapus + " tidak ditemukan.");
        }
        System.out.print("\nTekan Enter untuk Melanjutkan...");
        sc.nextLine();
    }

    // Memperbarui detail mahasiswa
    public void perbaruiMahasiswa(Scanner sc) {
        System.out.println("\n--- Perbarui Detail Mahasiswa ---");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa untuk diperbarui.");
            System.out.print("\nTekan Enter untuk Melanjutkan...");
            sc.nextLine();
            return;
        }

        System.out.print("Masukkan NIM Mahasiswa yang ingin diperbarui: ");
        String nimPerbarui = sc.nextLine();
        Mahasiswa mhsUntukDiperbarui = null;
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.nim.equals(nimPerbarui)) {
                mhsUntukDiperbarui = mhs;
                break;
            }
        }

        if (mhsUntukDiperbarui != null) {
            System.out.println("\nMahasiswa ditemukan:");
            mhsUntukDiperbarui.lihatDataDiri();
            System.out.println("\nApa yang ingin Anda perbarui?");
            System.out.println("1. Nama");
            System.out.println("2. Jenis Kelamin");
            System.out.print("Pilih opsi (1/2): ");
            String pilihanPerbarui = sc.nextLine();

            switch (pilihanPerbarui) {
                case "1":
                    System.out.print("Masukkan Nama Baru: ");
                    String namaBaru = sc.nextLine();
                    mhsUntukDiperbarui.setNama(namaBaru);
                    System.out.println("Nama berhasil diperbarui.");
                    break;
                case "2":
                    System.out.print("Masukkan Jenis Kelamin Baru (L/P): ");
                    String jenisKelaminBaru = sc.nextLine();
                    mhsUntukDiperbarui.setJenisKelamin(jenisKelaminBaru);
                    System.out.println("Jenis Kelamin berhasil diperbarui.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } else {
            System.out.println("\nMahasiswa dengan NIM " + nimPerbarui + " tidak ditemukan.");
        }
        System.out.print("\nTekan Enter untuk Melanjutkan...");
        sc.nextLine();
    }
}
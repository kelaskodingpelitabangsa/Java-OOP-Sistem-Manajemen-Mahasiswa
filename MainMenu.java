import java.util.Scanner;

class MainMenu {
    public void tampilkanMenu() {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("\t\t*******************************************");
        System.out.println("\t\t\t SISTEM MANAJEMEN MAHASISWA");
        System.out.println("\t\t*******************************************");
        System.out.println("\t\t\t --------------------");
        System.out.println("\t\t\t Dibuat oleh Satria Wiguna");
        System.out.println("\t\t\t --------------------");
        System.out.println("\n\nTekan 1 : Untuk Menambah Detail Mahasiswa");
        System.out.println("Tekan 2 : Untuk Melihat Detail Mahasiswa");
        System.out.println("Tekan 3 : Untuk Menghapus Mahasiswa");
        System.out.println("Tekan 4 : Untuk Memperbarui Detail Mahasiswa");
        System.out.println("Tekan 5 : Untuk Keluar dari Portal");
    }
}
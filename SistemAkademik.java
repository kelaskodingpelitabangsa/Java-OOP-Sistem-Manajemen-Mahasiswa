import java.util.Scanner;

public class SistemAkademik {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MainMenu menuUtama = new MainMenu();
        ManajemenMahasiswa manajemenMhs = new ManajemenMahasiswa();

        int pilihan = 0;

        do {
            menuUtama.tampilkanMenu();
            System.out.print("\nSilakan masukkan pilihan Anda: ");
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nInput tidak valid. Harap masukkan nomor.");
                System.out.print("\nTekan Enter untuk Melanjutkan...");
                scanner.nextLine();
                continue;
            }

            switch (pilihan) {
                case 1:
                    manajemenMhs.tambahMahasiswa(scanner);
                    break;
                case 2:
                    manajemenMhs.lihatMahasiswa(scanner);
                    break;
                case 3:
                    manajemenMhs.hapusMahasiswa(scanner);
                    break;
                case 4:
                    manajemenMhs.perbaruiMahasiswa(scanner);
                    break;
                case 5:
                    System.out.println("\n*****************************************");
                    System.out.println("$ Terima Kasih Telah Menggunakan Aplikasi Sistem Manajemen Mahasiswa :) ");
                    System.out.println("*****************************************");
                    System.out.println("\t\t by Satria Wiguna \n");
                    break;
                default:
                    System.out.println("\nPilihan tidak valid. Silakan coba lagi.");
                    System.out.print("\nTekan Enter untuk Melanjutkan...");
                    scanner.nextLine();
            }
        } while (pilihan != 5);

        scanner.close();
    }
}
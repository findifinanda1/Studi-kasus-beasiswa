import java.util.Scanner;

public class PendaftaranBeasiswa {

    static String[] nama = new String[100];
    static String[] nim = new String[100];
    static double[] ipk = new double[100];
    static String[] jenis = new String[100];
    static int[] penghasilan = new int[100];

    static int jumlah = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== Sistem Pendaftaran Beasiswa ===");
            System.out.println("1. Tambah Data Pendaftar Beasiswa");
            System.out.println("2. Tampilkan Semua Pendaftar");
            System.out.println("3. Cari Pendaftar berdasarkan Jenis Beasiswa");
            System.out.println("4. Hitung Rata-rata IPK per Jenis Beasiswa");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    tambah(sc);
                    break;
                case 2:
                    tampil();
                    break;
                case 3:
                    cari(sc);
                    break;
                case 4:
                    rataIPK();
                    break;
            }

        } while (pilihan != 5);

        System.out.println("Program selesai.");
    }

    static void tambah(Scanner sc) {

        System.out.print("Nama Mahasiswa: ");
        nama[jumlah] = sc.nextLine();

        System.out.print("NIM: ");
        nim[jumlah] = sc.nextLine();

        System.out.print("IPK terakhir: ");
        ipk[jumlah] = sc.nextDouble();
        sc.nextLine();

        String j;
        while (true) {
            System.out.print("Jenis Beasiswa (Reguler/Unggulan/Riset): ");
            j = sc.nextLine();

            if (j.equalsIgnoreCase("Reguler") ||
                j.equalsIgnoreCase("Unggulan") ||
                j.equalsIgnoreCase("Riset")) {
                break;
            }
            System.out.println("Jenis tidak valid!");
        }

        System.out.print("Penghasilan orang tua (maksimal 2000000): ");
        int p = sc.nextInt();
        sc.nextLine();

        if (p > 2000000) {
            System.out.println("Pendaftaran dibatalkan karena penghasilan melebihi batas maksimal.");
            return;
        }

        jenis[jumlah] = j;
        penghasilan[jumlah] = p;
        jumlah++;

        System.out.println("Pendaftaran berhasil disimpan. Total pendaftar: " + jumlah);
    }

    static void tampil() {

        if (jumlah == 0) {
            System.out.println("Belum ada pendaftar.");
            return;
        }

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nNama: " + nama[i]);
            System.out.println("NIM: " + nim[i]);
            System.out.println("IPK: " + ipk[i]);
            System.out.println("Jenis: " + jenis[i]);
        }
    }

    static void cari(Scanner sc) {

        System.out.print("Masukkan jenis beasiswa: ");
        String cari = sc.nextLine();

        boolean ada = false;

        for (int i = 0; i < jumlah; i++) {
            if (jenis[i].equalsIgnoreCase(cari)) {
                ada = true;
                System.out.println(nama[i] + " | " + nim[i] + " | IPK: " + ipk[i]);
            }
        }

        if (!ada) {
            System.out.println("Tidak ada pendaftar.");
        }
    }

    static void rataIPK() {

        double totalReg = 0, totalUng = 0, totalRis = 0;
        int jReg = 0, jUng = 0, jRis = 0;

        for (int i = 0; i < jumlah; i++) {
            if (jenis[i].equalsIgnoreCase("Reguler")) {
                totalReg += ipk[i];
                jReg++;
            } else if (jenis[i].equalsIgnoreCase("Unggulan")) {
                totalUng += ipk[i];
                jUng++;
            } else if (jenis[i].equalsIgnoreCase("Riset")) {
                totalRis += ipk[i];
                jRis++;
            }
        }

        if (jReg > 0)
            System.out.println("Reguler : rata-rata IPK = " + (totalReg / jReg));
        else
            System.out.println("Reguler : tidak ada pendaftar.");

        if (jUng > 0)
            System.out.println("Unggulan : rata-rata IPK = " + (totalUng / jUng));
        else
            System.out.println("Unggulan : tidak ada pendaftar.");

        if (jRis > 0)
            System.out.println("Riset : rata-rata IPK = " + (totalRis / jRis));
        else
            System.out.println("Riset : tidak ada pendaftar.");
    }
}

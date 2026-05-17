import java.util.Scanner;

class Menu {
    String nama;
    int harga;
    String kategori;

    Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class tugas2_jaka {

    static Scanner input = new Scanner(System.in);

    static Menu[] daftarMenu = new Menu[20];
    static int jumlahMenu = 8;

    public static void main(String[] args) {

        // Data awal menu
        daftarMenu[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[1] = new Menu("Mie Ayam", 20000, "Makanan");
        daftarMenu[2] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[3] = new Menu("Nasi Padang", 35000, "Makanan");

        daftarMenu[4] = new Menu("Es Teh", 10000, "Minuman");
        daftarMenu[5] = new Menu("Jus Jeruk", 15000, "Minuman");
        daftarMenu[6] = new Menu("Kopi Hitam", 12000, "Minuman");
        daftarMenu[7] = new Menu("Soda Gembira", 18000, "Minuman");

        int pilihMenu;

        do {
            System.out.println("\n===== APLIKASI RESTORAN =====");
            System.out.println("1. Pemesanan");
            System.out.println("2. Kelola Menu");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihMenu = input.nextInt();

            switch (pilihMenu) {
                case 1:
                    pemesanan();
                    break;

                case 2:
                    kelolaMenu();
                    break;

                case 3:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihMenu != 3);
    }

    // MENAMPILKAN MENU
    public static void tampilMenu() {

        System.out.println("\n===== MENU MAKANAN =====");

        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equals("Makanan")) {
                System.out.println(
                    (i + 1) + ". " +
                    daftarMenu[i].nama +
                    " - Rp" +
                    daftarMenu[i].harga
                );
            }
        }

        System.out.println("\n===== MENU MINUMAN =====");

        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equals("Minuman")) {
                System.out.println(
                    (i + 1) + ". " +
                    daftarMenu[i].nama +
                    " - Rp" +
                    daftarMenu[i].harga
                );
            }
        }
    }

    // PEMESANAN
    public static void pemesanan() {

        int[] pesanan = new int[50];
        int[] jumlah = new int[50];

        int index = 0;
        int pilihan;

        tampilMenu();

        while (true) {

            System.out.print("\nMasukkan nomor menu (0 = selesai): ");
            pilihan = input.nextInt();

            if (pilihan == 0) {
                break;
            }

            if (pilihan < 1 || pilihan > jumlahMenu) {
                System.out.println("Menu tidak tersedia!");
                continue;
            }

            System.out.print("Jumlah pesanan: ");
            pesanan[index] = pilihan - 1;
            jumlah[index] = input.nextInt();

            index++;
        }

        int subtotal = 0;
        int gratisMinuman = 0;

        for (int i = 0; i < index; i++) {
            subtotal += daftarMenu[pesanan[i]].harga * jumlah[i];
        }

        // Promo minuman
        if (subtotal > 50000) {

            for (int i = 0; i < index; i++) {

                if (
                    daftarMenu[pesanan[i]].kategori.equals("Minuman")
                    && jumlah[i] >= 2
                ) {

                    gratisMinuman = daftarMenu[pesanan[i]].harga;
                    break;
                }
            }
        }

        int totalSetelahPromo = subtotal - gratisMinuman;

        int diskon = 0;

        if (totalSetelahPromo > 100000) {
            diskon = totalSetelahPromo * 10 / 100;
        }

        int totalSetelahDiskon = totalSetelahPromo - diskon;

        int pajak = totalSetelahDiskon * 10 / 100;
        int pelayanan = 20000;

        int totalBayar = totalSetelahDiskon + pajak + pelayanan;

        // STRUK
        System.out.println("\n========= STRUK PEMBAYARAN =========");

        for (int i = 0; i < index; i++) {

            int totalItem =
                daftarMenu[pesanan[i]].harga * jumlah[i];

            System.out.println(
                daftarMenu[pesanan[i]].nama +
                " x" +
                jumlah[i] +
                " = Rp" +
                totalItem
            );
        }

        System.out.println("----------------------------------");
        System.out.println("Subtotal          : Rp" + subtotal);
        System.out.println("Promo Minuman     : Rp" + gratisMinuman);
        System.out.println("Diskon 10%        : Rp" + diskon);
        System.out.println("Pajak 10%         : Rp" + pajak);
        System.out.println("Biaya Pelayanan   : Rp" + pelayanan);
        System.out.println("----------------------------------");
        System.out.println("Total Bayar       : Rp" + totalBayar);
    }

    // KELOLA MENU
    public static void kelolaMenu() {

        int pilih;

        do {

            System.out.println("\n===== KELOLA MENU =====");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");
            System.out.print("Pilih: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    tambahMenu();
                    break;

                case 2:
                    ubahHarga();
                    break;

                case 3:
                    hapusMenu();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilih != 4);
    }

    // TAMBAH MENU
    public static void tambahMenu() {

        char lagi;

        do {

            System.out.print("Nama menu: ");
            String nama = input.nextLine();

            System.out.print("Harga: ");
            int harga = input.nextInt();
            input.nextLine();

            System.out.print("Kategori (Makanan/Minuman): ");
            String kategori = input.nextLine();

            daftarMenu[jumlahMenu] =
                new Menu(nama, harga, kategori);

            jumlahMenu++;

            System.out.print("Tambah lagi? (y/t): ");
            lagi = input.next().charAt(0);
            input.nextLine();

        } while (lagi == 'y' || lagi == 'Y');
    }

    // UBAH HARGA
    public static void ubahHarga() {

        tampilMenu();

        System.out.print("\nPilih nomor menu yang ingin diubah: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > jumlahMenu) {
            System.out.println("Menu tidak tersedia!");
            return;
        }

        System.out.print("Yakin ingin mengubah? (Ya/Tidak): ");
        input.nextLine();
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {

            System.out.print("Masukkan harga baru: ");
            int hargaBaru = input.nextInt();

            daftarMenu[nomor - 1].harga = hargaBaru;

            System.out.println("Harga berhasil diubah.");

        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    // HAPUS MENU
    public static void hapusMenu() {

        tampilMenu();

        System.out.print("\nPilih nomor menu yang ingin dihapus: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > jumlahMenu) {
            System.out.println("Menu tidak tersedia!");
            return;
        }

        System.out.print("Yakin ingin menghapus? (Ya/Tidak): ");
        input.nextLine();
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {

            for (int i = nomor - 1; i < jumlahMenu - 1; i++) {
                daftarMenu[i] = daftarMenu[i + 1];
            }

            jumlahMenu--;

            System.out.println("Menu berhasil dihapus.");

        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }
}

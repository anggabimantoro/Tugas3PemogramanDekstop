import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;

public class RestoranApp {
    
    private static Menu menuRestoran = new Menu();
    private static Scanner scanner = new Scanner(System.in);
    private static final String DEFAULT_FILE_MENU = "daftar_menu.txt";
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println(" ** Aplikasi Manajemen Restoran OOP Java ** ");
        System.out.println("===========================================");

        // Gunakan Locale.US untuk input konsol (agar input desimal menggunakan titik)
        scanner.useLocale(Locale.US); 

        // Muat menu saat aplikasi dimulai
        menuRestoran.muatMenuDariFile(DEFAULT_FILE_MENU);

        int pilihan = 0;
        do {
            try {
                tampilkanMenuUtama();
                System.out.print("Masukkan pilihan: ");
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Konsumsi newline
                
                switch (pilihan) {
                    case 1:
                        tambahItemMenu();
                        break;
                    case 2:
                        menuRestoran.tampilkanMenu();
                        break;
                    case 3:
                        buatPesananBaru();
                        break;
                    case 4:
                        simpanDanKeluar();
                        pilihan = 4; // Keluar dari loop
                        break;
                    case 5: // Opsi: Tampilkan File Menu dan MUAT ke memori
                        // PERBAIKAN: Variabel dideklarasikan dan diinisialisasi di sini
                        String namaFileMenuTampil = tampilkanDaftarMenuFiles(); 
                        if (namaFileMenuTampil != null) {
                            // MUAT FILE KE MEMORI
                            menuRestoran.muatMenuDariFile(namaFileMenuTampil); 
                            // Tampilkan isi file yang baru dimuat
                            tampilkanIsiFile(namaFileMenuTampil, "MENU"); 
                        }
                        break;
                    case 6: // Opsi: Tampilkan Struk dari File
                        String namaStrukFile = tampilkanDaftarStruk();
                        if (namaStrukFile != null) {
                            tampilkanIsiFile(namaStrukFile, "STRUK");
                        }
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Input harus berupa angka. Silakan coba lagi.");
                scanner.nextLine();
                pilihan = 0;
            }
            System.out.println("-------------------------------------------");
        } while (pilihan != 4);
    }

    // =====================================
    //          METHOD UTAMA
    // =====================================
    
    private static void simpanDanKeluar() {
        System.out.print("Masukkan nama file untuk menyimpan menu (Default: " + DEFAULT_FILE_MENU + "): ");
        String namaFileMenu = scanner.nextLine().trim();
        
        if (namaFileMenu.isEmpty()) {
            namaFileMenu = DEFAULT_FILE_MENU;
        }

        menuRestoran.simpanMenuKeFile(namaFileMenu);
        System.out.println("Terima kasih! Program selesai.");
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n** Menu Utama **");
        System.out.println("1. Tambah Item Baru ke Menu");
        System.out.println("2. Tampilkan Menu Restoran (Menu Aktif)");
        System.out.println("3. Terima Pesanan Pelanggan");
        System.out.println("4. Keluar & Simpan Menu");
        System.out.println("5. Pilih & Muat File Menu Lama");
        System.out.println("6. Tampilkan Struk Pesanan dari File");
    }



    private static void tambahItemMenu() {
        System.out.println("\n** Tambah Item Baru **");
        System.out.println("1. Makanan | 2. Minuman | 3. Diskon");
        System.out.print("Pilih jenis item (1/2/3): ");
        
        try {
            int jenis = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Nama Item: ");
            String nama = scanner.nextLine();
            
            switch (jenis) {
                case 1: // Makanan
                    System.out.print("Harga (contoh: 55000.00): ");
                    double hargaMkn = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Jenis Makanan (Utama/Penutup/dll): ");
                    String jenisMkn = scanner.nextLine();
                    menuRestoran.tambahItem(new Makanan(nama, hargaMkn, jenisMkn));
                    break;
                case 2: // Minuman
                    System.out.print("Harga (contoh: 20000.00): ");
                    double hargaMnm = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Jenis Minuman (Dingin/Panas/Jus/dll): ");
                    String jenisMnm = scanner.nextLine();
                    menuRestoran.tambahItem(new Minuman(nama, hargaMnm, jenisMnm));
                    break;
                case 3: // Diskon
                    System.out.print("Persentase Diskon (contoh: 0.15 untuk 15%): ");
                    double diskon = scanner.nextDouble();
                    scanner.nextLine();
                    menuRestoran.tambahItem(new Diskon(nama, diskon));
                    break;
                default:
                    System.out.println("Pilihan jenis item tidak valid.");
            }
            System.out.println("Item berhasil ditambahkan!");
        } catch (InputMismatchException e) {
            System.err.println("❌ ERROR: Input harga atau persentase diskon harus berupa angka (Gunakan titik '.' sebagai desimal).");
            scanner.nextLine();
        }
    }

    private static void buatPesananBaru() {
        if (menuRestoran.getDaftarMenu().isEmpty()) {
            System.out.println("⚠️ Menu masih kosong. Silakan tambahkan item terlebih dahulu.");
            return;
        }

        Pesanan pesanan = new Pesanan();
        String namaItem = "";
        
        System.out.println("\n** Menerima Pesanan **");
        menuRestoran.tampilkanMenu();
        
        while (true) {
            System.out.print("Masukkan nama item yang dipesan (atau 'SELESAI'): ");
            namaItem = scanner.nextLine().trim();

            if (namaItem.equalsIgnoreCase("SELESAI")) {
                break;
            }

            MenuItem item = menuRestoran.cariItem(namaItem);
            
            if (item == null) {
                System.out.println("❌ **ITEM TIDAK DITEMUKAN!** Item '" + namaItem + "' tidak ada dalam menu. Coba lagi.");
            } else {
                pesanan.tambahItemPesanan(item);
            }
        }
        
        if (pesanan.hitungTotal() > 0) {
            System.out.println("\n*** Total Biaya: Rp " + String.format(Locale.forLanguageTag("id-ID"), "%,.2f", pesanan.hitungTotal()) + " ***");
            pesanan.tampilkanStruk();
            
            System.out.print("Masukkan Nama Pelanggan untuk Struk: ");
            String namaPelanggan = scanner.nextLine();
            pesanan.simpanStrukKeFile(namaPelanggan);
        } else {
             System.out.println("Pesanan dibatalkan atau kosong.");
        }
    }

    private static void tampilkanIsiFile(String namaFile, String jenisFile) {
        System.out.println("\n** ISI FILE " + jenisFile.toUpperCase() + " (" + namaFile + ") **");

        try (Scanner fileScanner = new Scanner(new File(namaFile))) {
            int lineNumber = 1;
            
            if (jenisFile.equalsIgnoreCase("MENU")) {
                System.out.println("----------------------------------------------------------------------");
                System.out.printf("| NO | %-10s | %-20s | %-10s | %-10s |\n", "KATEGORI", "NAMA ITEM", "HARGA", "DETAIL");
                System.out.println("----------------------------------------------------------------------");
            } else {
                 System.out.println("------------------------------------------");
            }

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                
                if (jenisFile.equalsIgnoreCase("MENU")) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 4) {
                        String kategori = parts[0];
                        String nama = parts[1];
                        String harga = parts[2];
                        String detail = parts[3];

                        System.out.printf("| %-2d | %-10s | %-20s | %-10s | %-10s |\n", 
                                            lineNumber, kategori, nama, harga, detail);
                    } else {
                        System.out.println(String.format("%02d", lineNumber) + ": " + line);
                    }
                } else {
                    System.out.println(String.format("%02d", lineNumber) + ": " + line);
                }
                lineNumber++;
            }
            
            if (jenisFile.equalsIgnoreCase("MENU")) {
                System.out.println("----------------------------------------------------------------------");
            }
            
            System.out.println("✅ Pembacaan file selesai.");
        } catch (FileNotFoundException e) {
            System.err.println("❌ ERROR: File " + jenisFile + " '" + namaFile + "' tidak ditemukan.");
        }
    }

    private static String tampilkanDaftarMenuFiles() {
        File currentDir = new File(".");
        // Kriteria: Cari semua file .txt yang TIDAK diawali dengan "Struk_"
        File[] files = currentDir.listFiles((dir, name) -> 
            name.toLowerCase().endsWith(".txt") && !name.startsWith("Struk_")); 

        if (files == null || files.length == 0) {
            System.out.println("⚠️ Tidak ada file menu yang ditemukan.");
            return null;
        }

        System.out.println("\n===== Daftar File Menu Ditemukan =====");
        for (int i = 0; i < files.length; i++) {
            System.out.println(String.format("%d. %s", (i + 1), files[i].getName()));
        }
        System.out.println("======================================");
        
        try {
            System.out.print("Masukkan nomor file menu yang ingin ditampilkan (0 untuk Batal): ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); 

            if (pilihan == 0) {
                return null;
            }

            if (pilihan > 0 && pilihan <= files.length) {
                return files[pilihan - 1].getName(); 
            } else {
                System.err.println("❌ Pilihan nomor tidak valid.");
                return null;
            }
        } catch (InputMismatchException e) {
            System.err.println("❌ Input harus berupa nomor.");
            scanner.nextLine();
            return null;
        }
    }
    
    private static String tampilkanDaftarStruk() {
        File currentDir = new File(".");
        File[] files = currentDir.listFiles((dir, name) -> name.startsWith("Struk_") && name.toLowerCase().endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("⚠️ Tidak ada file struk pesanan yang ditemukan.");
            return null;
        }

        System.out.println("\n===== Daftar Struk Pesanan Ditemukan =====");
        for (int i = 0; i < files.length; i++) {
            System.out.println(String.format("%d. %s", (i + 1), files[i].getName()));
        }
        System.out.println("=========================================");
        
        try {
            System.out.print("Masukkan nomor struk yang ingin ditampilkan (0 untuk Batal): ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); 

            if (pilihan == 0) {
                return null; 
            }

            if (pilihan > 0 && pilihan <= files.length) {
                return files[pilihan - 1].getName();
            } else {
                System.err.println("❌ Pilihan nomor tidak valid.");
                return null;
            }
        } catch (InputMismatchException e) {
            System.err.println("❌ Input harus berupa nomor.");
            scanner.nextLine();
            return null;
        }
    }
}
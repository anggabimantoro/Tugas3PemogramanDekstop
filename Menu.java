import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale; // Penting untuk konsistensi angka

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        this.daftarMenu = new ArrayList<>();
    }

    // Metode untuk menambah item baru
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    // Metode untuk mencari item berdasarkan nama
    public MenuItem cariItem(String nama) {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama.trim())) {
                return item;
            }
        }
        return null;
    }

    // Metode untuk menampilkan menu
    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("--- ⚠️ Menu aktif saat ini kosong. ---");
            return;
        }

        System.out.println("\n===== Daftar Menu Aktif =====");
        for (MenuItem item : daftarMenu) {
            // Polymorphism: Panggilan ke tampilMenu() yang sesuai
            item.tampilMenu(); 
        }
        System.out.println("============================");
    }

    // Getter untuk akses ke daftar menu
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    // Metode untuk menyimpan menu ke file (Operasi File - Penulisan)
    public void simpanMenuKeFile(String namaFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                // Gunakan Locale.US untuk memastikan HARGA ditulis dengan TITIK desimal
                String line = String.format(Locale.US, "%s|%s|%.2f|", 
                                            item.getKategori(), item.getNama(), item.getHarga());
                
                if (item instanceof Makanan) {
                    line += ((Makanan) item).getJenisMakanan();
                } else if (item instanceof Minuman) {
                    line += ((Minuman) item).getJenisMinuman();
                } else if (item instanceof Diskon) {
                    line += ((Diskon) item).getPersentaseDiskon();
                }
                writer.println(line);
            }
            System.out.println("✅ Menu berhasil disimpan ke: " + namaFile);
        } catch (IOException e) {
            System.err.println("❌ Gagal menyimpan menu ke file: " + e.getMessage());
        }
    }
    
    // Metode untuk memuat menu dari file (Operasi File - Pembacaan)
    public void muatMenuDariFile(String namaFile) {
        daftarMenu.clear(); // Bersihkan daftar menu saat ini sebelum memuat
        
        try (Scanner scanner = new Scanner(new File(namaFile))) {
            // Gunakan Locale.US pada Scanner File untuk membaca angka yang disimpan dengan titik
            scanner.useLocale(Locale.US); 

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                
                if (line.isEmpty()) continue; // Abaikan baris kosong
                
                String[] parts = line.split("\\|");
                
                // Pastikan baris data memiliki minimal 4 bagian
                if (parts.length >= 4) {
                    String kategori = parts[0];
                    String nama = parts[1];
                    
                    // Pastikan parsing harga dan diskon berjalan lancar
                    try {
                        double harga = Double.parseDouble(parts[2]);
                        
                        MenuItem item = null;
                        if (kategori.equalsIgnoreCase("Makanan")) {
                            item = new Makanan(nama, harga, parts[3]);
                        } else if (kategori.equalsIgnoreCase("Minuman")) {
                            item = new Minuman(nama, harga, parts[3]);
                        } else if (kategori.equalsIgnoreCase("Diskon")) {
                            double diskon = Double.parseDouble(parts[3]);
                            item = new Diskon(nama, diskon);
                        }
                        
                        if (item != null) {
                            daftarMenu.add(item);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("❌ GAGAL PARSING: Data '" + line + "' tidak valid (Harga/Diskon).");
                    }
                }
            }
            System.out.println("✅ Menu berhasil dimuat dari: " + namaFile);
            System.out.println("   Jumlah item yang berhasil dimuat: " + daftarMenu.size() + " item.");
            
        } catch (FileNotFoundException e) {
            System.out.println("ℹ️ File menu (" + namaFile + ") tidak ditemukan. Memulai dengan menu kosong.");
        }
    }
}
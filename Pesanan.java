import java.io.*;
import java.util.ArrayList;
import java.util.Date;

public class Pesanan {
    // Menyimpan item yang dipesan dan Diskon yang diterapkan (jika ada)
    private ArrayList<MenuItem> itemPesanan; 
    private double totalBiaya;
    private Diskon diskonDiterapkan;

    public Pesanan() {
        this.itemPesanan = new ArrayList<>();
        this.totalBiaya = 0.0;
        this.diskonDiterapkan = null;
    }

    // Metode untuk menambah item ke pesanan
    public void tambahItemPesanan(MenuItem item) {
        if (item instanceof Diskon) {
            // Diskon hanya bisa diterapkan sekali
            this.diskonDiterapkan = (Diskon) item;
            System.out.println("✅ Diskon **" + item.getNama() + "** berhasil diterapkan!");
        } else {
            itemPesanan.add(item);
            System.out.println("✅ **" + item.getNama() + "** ditambahkan ke pesanan.");
        }
    }

    // Metode untuk menghitung total biaya
    public double hitungTotal() {
        double subtotal = 0.0;
        
        // Struktur Pengulangan: Menjumlahkan harga semua item non-diskon
        for (MenuItem item : itemPesanan) {
            subtotal += item.getHarga();
        }

        double totalAkhir = subtotal;
        
        // Struktur Keputusan: Menerapkan diskon jika ada
        if (diskonDiterapkan != null) {
            double potDiskon = subtotal * diskonDiterapkan.getPersentaseDiskon();
            totalAkhir = subtotal - potDiskon;
            System.out.printf("  Potongan Diskon (%.0f%%): - Rp %,.2f\n", 
                                diskonDiterapkan.getPersentaseDiskon() * 100, potDiskon);
        }
        
        this.totalBiaya = totalAkhir;
        return totalAkhir;
    }

    // Metode untuk menampilkan struk pesanan
    public void tampilkanStruk() {
        System.out.println("\n============ STRUK PESANAN =============");
        System.out.println("Tanggal: " + new Date());
        System.out.println("----------------------------------------");
        
        double subtotal = 0.0;
        for (MenuItem item : itemPesanan) {
            System.out.printf("%-20s Rp %,.2f\n", item.getNama(), item.getHarga());
            subtotal += item.getHarga();
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("%-20s Rp %,.2f\n", "SUBTOTAL:", subtotal);
        
        if (diskonDiterapkan != null) {
            double potDiskon = subtotal * diskonDiterapkan.getPersentaseDiskon();
            System.out.printf("%-20s - Rp %,.2f\n", 
                                "DISKON (" + diskonDiterapkan.getNama() + "):", potDiskon);
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("%-20s **Rp %,.2f**\n", "TOTAL AKHIR:", hitungTotal());
        System.out.println("========================================");
    }
    
    // Metode untuk menyimpan struk ke file
    public void simpanStrukKeFile(String namaPelanggan) {
        String namaFile = "Struk_" + namaPelanggan.replaceAll("\\s+", "_") + "_" + System.currentTimeMillis() + ".txt";
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            writer.println("============ STRUK PESANAN =============");
            writer.println("Tanggal: " + new Date());
            writer.println("Nama Pelanggan: " + namaPelanggan);
            writer.println("----------------------------------------");
            
            double subtotal = 0.0;
            for (MenuItem item : itemPesanan) {
                writer.printf("%-20s Rp %,.2f\n", item.getNama(), item.getHarga());
                subtotal += item.getHarga();
            }
            
            writer.println("----------------------------------------");
            writer.printf("%-20s Rp %,.2f\n", "SUBTOTAL:", subtotal);
            
            if (diskonDiterapkan != null) {
                double potDiskon = subtotal * diskonDiterapkan.getPersentaseDiskon();
                writer.printf("%-20s - Rp %,.2f\n", 
                                "DISKON (" + diskonDiterapkan.getNama() + "):", potDiskon);
            }
            
            writer.println("----------------------------------------");
            writer.printf("%-20s **Rp %,.2f**\n", "TOTAL AKHIR:", hitungTotal());
            writer.println("========================================");
            
            System.out.println("✅ Struk pesanan berhasil disimpan ke: " + namaFile);
        } catch (IOException e) {
            System.err.println("❌ Gagal menyimpan struk ke file: " + e.getMessage());
        }
    }
}
public class Makanan extends MenuItem {
    private String jenisMakanan; // Contoh: "Utama", "Pembuka", "Penutup"

    public Makanan(String nama, double harga, String jenisMakanan) {
        // Panggil konstruktor kelas dasar
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        // Implementasi metode abstrak dari MenuItem (Polymorphism)
        System.out.printf("  [MKN] %-20s | Harga: Rp %,.2f | Jenis: %s\n", nama, harga, jenisMakanan);
    }
    
    // Getter khusus
    public String getJenisMakanan() {
        return jenisMakanan;
    }
}
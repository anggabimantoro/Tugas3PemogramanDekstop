public class Minuman extends MenuItem {
    private String jenisMinuman; // Contoh: "Dingin", "Panas", "Jus"

    public Minuman(String nama, double harga, String jenisMinuman) {
        // Panggil konstruktor kelas dasar
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        // Implementasi metode abstrak dari MenuItem (Polymorphism)
        System.out.printf("  [MNM] %-20s | Harga: Rp %,.2f | Jenis: %s\n", nama, harga, jenisMinuman);
    }
    
    // Getter khusus
    public String getJenisMinuman() {
        return jenisMinuman;
    }
}
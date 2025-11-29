public abstract class MenuItem {
   
    protected String nama;
    protected double harga;
    protected String kategori; 

    // Konstruktor
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }


    public abstract void tampilMenu();

    // Getter untuk mengakses atribut dari luar (Encapsulation)
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }
    
   
}
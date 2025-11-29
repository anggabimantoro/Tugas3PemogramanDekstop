public class Diskon extends MenuItem {
    private double persentaseDiskon; // Dalam bentuk 0.10 untuk 10%

    public Diskon(String nama, double persentaseDiskon) {
        // Diskon tidak memiliki harga beli, set harga ke 0 atau nilai default.
        super(nama, 0.0, "Diskon");
        this.persentaseDiskon = persentaseDiskon;
    }

    @Override
    public void tampilMenu() {
        // Implementasi metode abstrak dari MenuItem (Polymorphism)
        System.out.printf("  [DSK] %-20s | Diskon: %.0f%% \n", nama, persentaseDiskon * 100);
    }

    public double getPersentaseDiskon() {
        return persentaseDiskon;
    }
}
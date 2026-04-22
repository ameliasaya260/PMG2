package Main.java;

public class Main {
    public static void main(String[] args) {
        produk p = new Produk(nama : "Indomei Goreng", harga : 3500, stok : 100, Kategori : "Makanan");

        System.out.println(p.stok);
        System.out.println(p.harga);
        System.out.println(p.Kategori);
            System.out.println(p.nama);

            p.tampilInfo();
    }
    

}
   
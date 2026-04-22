

public class Main {
    public static void main(String[] args) {
        produk p = new produk( "Indomei Goreng", harga : 3500, stok : 100, Kategori : "Makanan");

        System.out.println(p.getNama());
        System.out.println(p.getHarga());

        p.setHarga(4000);
        System.out.println(p.getHarga());
     
    }
    

}
   
package toko;

public class pemasukan {
    private double totalPemasukan;

    public pemasukkan(String nama, double harga, int stok, String Kategori) {
        super(nama, harga, stok, Kategori);
        this.totalPemasukan = 0;
    }
    public void tambahPemasukan(int jumlah) {
        if (jumlah <= stok ) {
             totalpemsukan  += jumlah * harga;
            stok -= jumlah;
        }else{
            System.out.println("Stok tidak cukup.");
        }
    }
    
}

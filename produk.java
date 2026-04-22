public class produk {
    private String nama; 
    String Kategori;
    private  double harga;
    private  int stok;

    public produk(String nama, double harga, int stok, String Kategori){
       this.nama = nama;
       this.harga = harga;
       this.stok = stok;
       this.Kategori = Kategori;
 
    } 

    
        
    public String getNama() {
        return nama;
    }

      public double getHarga() {
        return harga;
    }
    public int getStok() {
        return stok;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    public void setStok(int stok) {
        this.stok = stok;
    }
    
    public void tampilInfo(){
        System.out.println("Nama Produk: " + nama);
        System.out.println("Kategori: " + Kategori);
        System.out.println("Harga: Rp" + harga);
        System.out.println("Stok: " + stok);
        System.out.println("");
        
    }
        


    
}

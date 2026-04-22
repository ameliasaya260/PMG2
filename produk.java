public class produk {
    private String nama; 
    String Kategori;
    protected double harga;
    public int stok;

    public produk(String nama, double harga, int stok, String Kategori){
       this.nama = nama;
       this.harga = harga;
       this.stok = stok;
       this.Kategori = Kategori;
 
    } 
    public void tampilInfo(){
        System.out.println("Nama Produk: " + nama);
        System.out.println("Kategori: " + Kategori);
        System.out.println("Harga: Rp" + harga);
        System.out.println("Stok: " + stok);
        System.out.println("");
        
    }
        


    
}

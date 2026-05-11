public abstract class produk{
    private String nama;
    private double harga;
    private int stok;

    public produk(String nama, double harga, int stok){
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public int getstok(){
        return stok;
    }

    public void setstok(int jumlah){
        stok -= jumlah;
    }

    public void tampilinfo(){
        System.out.println("nama :" + nama);
        System.out.println("harga :" + harga);
        System.out.println("stok :" + stok);
    }

    public double hitungTotalHarga(int jumlah){
        return jumlah * harga;
    }

    public abstract double hitungTotalBayar(int jumlah);
}
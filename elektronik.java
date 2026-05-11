public class elektronik extends produk {
    private int garansi;
    private String merk;

    public elektronik(String nama, double harga, int stok, int garansi, String merk){
        super(nama, harga, stok);
        this.garansi = garansi;
        this.merk = merk;
    }

    @Override
    public double hitungTotalBayar(int jumlah){
        return hitungTotalHarga(jumlah) * 0.85;
    }

    @Override
    public void tampilinfo(){
        super.tampilinfo();
        System.out.println("garansi :" + garansi);
        System.out.println("merk :" + merk);
    }
}

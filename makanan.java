public class makanan extends produk {
    private String expired;

    public makanan(String nama, double harga, int stok, String expired){
        super(nama, harga, stok);
        this.expired = expired;
    }

    @Override
    public double hitungTotalBayar(int jumlah){
        return hitungTotalHarga(jumlah) * 0.5;
    }

    @Override
    public void tampilinfo(){
        super.tampilinfo();
        System.out.println("expired :" + expired);
    }
}

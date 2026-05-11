public class kasir {
    private String namaKasir;

    public kasir(String namaKasir){
        this.namaKasir = namaKasir;
    }

    public void transaksi(produk p, int jumlah){
        double hargaAkhir = 0.0;

        if (jumlah > p.getstok()){
            System.out.println("stok melebihi batas");
        }else {
            hargaAkhir = p.hitungTotalBayar(jumlah);
            p.setstok(jumlah);
        }

        System.out.println("===Sinar Jaya===");
        System.out.println("nama kasir :" + namaKasir);
        System.out.println("jumlah beli :" + jumlah);
        System.out.println("total harga :" + hargaAkhir);
        System.out.println("sisa stok :" + p.getstok());
    }
}

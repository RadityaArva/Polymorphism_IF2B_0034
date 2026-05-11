public class main {
    public static void main(String[] args){
        produk p = new elektronik ("kulkas", 5000000, 5, 1, "samsung");
        produk p2 = new makanan ("roti", 5000, 50, "2020");
        kasir k = new kasir ("sodiq");

        p.tampilinfo();
        k.transaksi(p, 1);

        System.out.println();
        System.out.println();
        p2.tampilinfo();
        k.transaksi(p2, 10);

    }
}

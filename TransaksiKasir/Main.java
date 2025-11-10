package TransaksiKasir;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM KASIR TOKO SEDERHANA ===");
        Kasir kasir = new Kasir("Budi Santoso", "K001");
        Transaksi transaksi = kasir.inputTransaksi();
        if (transaksi.getMacamItem() > 0) {
            System.out.println("\nStatistik Transaksi:");
            System.out.println("- Jumlah item: " + transaksi.getMacamItem());
            System.out.println("- Total transaksi: Rp" + String.format("%,.0f", transaksi.getTotal()));
            System.out.println("Transaksi selesai dengan sukses!");
        }
    }
}

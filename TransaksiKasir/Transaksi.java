package TransaksiKasir;

import java.util.ArrayList;
import java.util.List;

class Transaksi {
    private List<ItemBelanja> itemBelanja;
    private double total;
    public Transaksi(){
        this.itemBelanja = new ArrayList<>();
        this.total = 0;
    }
    public void tambahItem(ItemBelanja item){
        this.itemBelanja.add(item);
        System.out.println(item.getNama() + " ditambahkan: " + item.getJumlah() + " x Rp" + String.format("%,.0f", item.getHarga()));
    }
    public boolean validasiInput(double harga, int jumlah){
        if (harga <= 0){
            System.out.println("Harga harus lebih dari 0");
            return false;
        }
        if (jumlah <= 0){
            System.out.println("Jumlah harus lebih dari 0");
            return false;
        }
        return true;
    }
    public double hitungTotal(){
        this.total = 0;
        for (ItemBelanja item : this.itemBelanja){
            this.total += item.getSubtotal();
        }
        System.out.println("\nTotal belanja dihitung: Rp" + String.format("%,.0f", this.total));
        return this.total;
    }
    public void cetakStruk(){
        System.out.println("\n" + "=".repeat(50));
        System.out.printf("%31s","STRUK BELANJA");
        System.out.println("\n" + "=".repeat(50));
        System.out.printf("%-18s%-6s%-12s%s\n","Item","Jml","Harga","Subtotal");
        System.out.println("-".repeat(50));
        for (ItemBelanja item : this.itemBelanja){
            System.out.println(item.showSubtotal());
        }
        System.out.println("=".repeat(50));
        System.out.printf("TOTAL: Rp%,.0f%n", hitungTotal());
        System.out.println("=".repeat(50));
        System.out.println("Terima kasih atas kunjungan Anda!");
    }
    public void tampilkanRingkasan(){
        if (this.itemBelanja.isEmpty()){
            System.out.println("Belum ada item dalam transaksi");
            return;
        }
        System.out.println("\n--- Ringkasan Sementara ---");
        double totalSementara = 0.0;
        for (ItemBelanja item : this.itemBelanja) {
            System.out.println(item.showSubtotal());
            totalSementara += item.getSubtotal();
        }
        System.out.printf("Total sementara: Rp%,.0f\n", totalSementara);
    }
    public List<ItemBelanja> getItems(){
        return this.itemBelanja;
    }
    public double getTotal(){
        return hitungTotal();
    }
    public int getMacamItem(){
        return this.itemBelanja.size();
    }
}

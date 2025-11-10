package TransaksiKasir;

class ItemBelanja {
    private String nama;
    private double harga;
    private int jumlah;
    public ItemBelanja(String nama, double harga, int jumlah){
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }
    public double getSubtotal(){
        return this.harga * this.jumlah;
    }
    public String getNama(){
        return this.nama;
    }
    public double getHarga(){
        return this.harga;
    }
    public int getJumlah(){
        return this.jumlah;
    }
    public String showSubtotal(){
        return String.format("%-15s %2d x Rp%8.0f = Rp%10.0f",nama, jumlah, harga, getSubtotal());
    }
}

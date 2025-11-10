package TransaksiKasir;

import java.util.Scanner;

class Kasir {
    private String nama;
    private String idKasir;
    public Kasir(String nama, String idKasir){
        this.nama = nama;
        this.idKasir = idKasir;
    }
    public Transaksi inputTransaksi(){
        Scanner userInput = new Scanner(System.in);
        Transaksi transaksi = new Transaksi();
        System.out.println("\nKasir: " + this.nama + " (" + this.idKasir + ")");
        System.out.println("Memulai transaksi baru...");
        while(true){
            System.out.print("\nMasukkan Nama item (atau ketik 'selesai' untuk menghitung total): ");
            String namaItem = userInput.nextLine();
            if (namaItem.equalsIgnoreCase("selesai")) {
                break;
            }
            if (namaItem.trim().isEmpty()) {
                System.out.println("Nama item tidak boleh kosong");
                continue;
            }
            try {
                System.out.print("Masukkan Harga per item: Rp");
                double harga = userInput.nextDouble();
                System.out.print("Masukkan Jumlah: ");
                int jumlah = userInput.nextInt();
                userInput.nextLine();
                if (transaksi.validasiInput(harga, jumlah)) {
                    ItemBelanja item = new ItemBelanja(namaItem, harga, jumlah);
                    transaksi.tambahItem(item);
                    transaksi.tampilkanRingkasan();
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid! Harap masukkan angka.");
                userInput.nextLine();
            }
        }
        if (transaksi.getMacamItem() > 0) {
            System.out.println("\nMenghitung total belanja...");
            long startTime = System.currentTimeMillis();
            double total = transaksi.hitungTotal();
            long endTime = System.currentTimeMillis();
            System.out.printf("Waktu perhitungan: %d ms%n", (endTime - startTime));
            System.out.println("\nMencetak struk...");
            transaksi.cetakStruk();
        } 
        else {
            System.out.println("Tidak ada item yang dimasukkan. Transaksi dibatalkan.");
        }
        return transaksi;
    }
    public String getNama(){
        return this.nama;
    }
    public String getIdKasir(){
        return this.idKasir;
    }
}

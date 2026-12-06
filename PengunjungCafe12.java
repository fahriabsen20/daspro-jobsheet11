public class PengunjungCafe12 {

    static void daftarPengunjung(int nomorMeja,String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    public static void main(String[] args) {

        daftarPengunjung(1,"Ali", "Budi", "Citra");
        daftarPengunjung(2,"Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        String [] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(4, tamu);

        System.out.println("Total (1 argumen): " + hitungTotalBelanja(15000));
        System.out.println("Total (3 argumen): " + hitungTotalBelanja(15000, 20000, 12500));
        System.out.println("Total (5 argumen): " + hitungTotalBelanja(15000, 20000, 12500, 8000, 10000));
    }
}
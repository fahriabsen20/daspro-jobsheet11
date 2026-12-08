import java.util.Scanner;
public class RekapLaundry12 {
    
    static String[] layanan = {"Cuci kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data, Scanner input) {
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-8s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[idxMax] + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total Pendapatan 6 hari: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, input);

        System.out.println("\n=== BERAT CUCIAN (KG) ===");
        tampilTabel(data);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(data);

        int idxHariTersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHariTersibuk]);

        System.out.println("\n=== PENDAPATAN ===");
        hitungPendapatan(data);

        input.close();
    }
}
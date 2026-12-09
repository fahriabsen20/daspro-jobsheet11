import java.util.Scanner;
public class RekapLaundry12 {
    
    static void inputData(int[][] data, String[] layanan, Scanner input) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan) {
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%10s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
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

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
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

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan " + data[0].length + " hari: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = input.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = input.nextInt();
        input.nextLine(); // buang sisa enter

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = input.nextInt();
            input.nextLine();
        }

        int[][] data = new int[jmlLayanan][jmlHari];
        inputData(data, layanan, input);

        System.out.println("\n=== TABEL BERAT CUCIAN (kg) ===");
        tampilTabel(data, layanan);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));

        System.out.println("\n=== PENDAPATAN ===");
        hitungPendapatan(data, layanan, harga);

        input.close();
    }
}
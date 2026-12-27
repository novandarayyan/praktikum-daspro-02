package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry02 {
    static void inputData(int[][] data, String[] namaLayanan, String[] namaHari, Scanner input) {
        System.out.println("Input berat cucian setiap layanan untuk setiap hari (kg):");
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + namaHari[j] + ": ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] namaLayanan, int[] hargaPerKg, String[] namaHari) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String h : namaHari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
        int idxMax = 0;
        int totalMax = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > totalMax) {
                totalMax = total;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat cucian tertinggi: "
                + namaLayanan[idxMax] + " (" + totalMax + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int totalMax = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalMax) {
                totalMax = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN SELAMA 6 HARI ===");
        long totalPendapatan = 0;

        for (int i = 0; i < data.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatan = (long) totalKg * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.println(namaLayanan[i] + ": " + totalKg + " kg x Rp" + hargaPerKg[i] + " = Rp" + pendapatan);
        }

        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namaLayanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
        String[] namaHari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

        int[][] data = new int[namaLayanan.length][namaHari.length];

        inputData(data, namaLayanan, namaHari, input);
        tampilTabel(data, namaLayanan, hargaPerKg, namaHari);
        tampilLayananTertinggi(data, namaLayanan);

        int idxHariTersibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxHariTersibuk]);

        tampilPendapatan(data, namaLayanan, hargaPerKg);

        input.close();
    }
}
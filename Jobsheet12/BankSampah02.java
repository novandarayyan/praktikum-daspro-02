package Jobsheet12;

import java.util.Scanner;

public class BankSampah02 {
    static double[] inputSetoran(int n, Scanner input) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN SAMPAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        double[] dataSetoran = inputSetoran(n, input);
        tampilSetoran(dataSetoran);

        System.out.println("\n=== SALDO SETIAP NASABAH (Rp3.000/kg) ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("Nasabah dengan setoran terbanyak: Nasabah ke-" + (idxTerbanyak + 1)
                + " (" + dataSetoran[idxTerbanyak] + " kg)");

        input.close();
    }
}
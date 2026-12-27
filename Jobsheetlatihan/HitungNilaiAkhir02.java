package Jobsheetlatihan;

import java.util.Scanner;

public class HitungNilaiAkhir02 {

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (kuis * 0.20) + (uts * 0.25) + (uas * 0.35) + (rataTugas * 0.20);
    }

    static String tentukanStatus(double na) {
        return (na >= 60) ? "LULUS" : "TIDAK LULUS";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n, p, k, jmlLulus, jmlTidakLulus;
        String nama, status;
        String[] label = {"Kuis", "UTS", "UAS", "Tugas 1", "Tugas 2", "Tugas 3", "Tugas 4", "Tugas 5"};
        double[] nilai = new double[8];
        double totalTugas, rataTugas, na;

        jmlLulus = 0;
        jmlTidakLulus = 0;

        System.out.print("Masukkan jumlah mahasiswa: ");
        n = input.nextInt();
        input.nextLine();

        for (p = 0; p < n; p++) {
            System.out.print("\nMasukkan nama mahasiswa ke-" + (p + 1) + ": ");
            nama = input.nextLine();

            for (k = 0; k <= 7; k++) {
                do {
                    System.out.print("Masukkan nilai " + label[k] + ": ");
                    nilai[k] = input.nextDouble();
                    if (nilai[k] < 0 || nilai[k] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (nilai[k] < 0 || nilai[k] > 100);
            }
            input.nextLine();

            totalTugas = 0;
            for (k = 3; k <= 7; k++) {
                totalTugas += nilai[k];
            }
            rataTugas = totalTugas / 5;

            na = hitungNilaiAkhir(nilai[0], nilai[1], nilai[2], rataTugas);
            status = tentukanStatus(na);

            System.out.println("Nama: " + nama + " | Nilai Akhir: " + na + " | Status: " + status);

            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }
        }

        System.out.println("\nJumlah mahasiswa: " + n);
        System.out.println("Jumlah lulus: " + jmlLulus);
        System.out.println("Jumlah tidak lulus: " + jmlTidakLulus);

        input.close();
    }
}
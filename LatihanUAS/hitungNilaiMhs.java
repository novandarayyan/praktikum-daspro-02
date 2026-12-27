package LatihanUAS;

import java.util.Arrays;
import java.util.Scanner;

public class hitungNilaiMhs {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double tugas[] = new double[5];

        double kuis, uts, uas, rataTugas, totalTugas = 0, nilaiAkhir;
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        char tambah;
        String nama, status;

        System.out.print("Masukkan nama anda: ");
        nama = input.nextLine();

        do {
            System.out.print("Masukkan nilai kuis: ");
            kuis = input.nextInt();
            if (kuis < 0 || kuis > 100) {
                System.out.println("Nilai Tidak Valid");
            }
        } while (kuis < 0 || kuis <= 100);

        do {
            System.out.print("Masukkan nilai UTS: ");
            uts = input.nextInt();
            if (uts < 0 || uts > 100) {
                System.out.println("Nilai Tidak Valid");
            }
        } while (uts >= 0 || uts <= 100);

        do {
            System.out.print("Masukkan nilai UAS: ");
            uas = input.nextInt();
            if (uas < 0 || uas > 100) {
                System.out.println("Nilai Tidak Valid");
            }
        } while (uas >= 0 || uas <= 100);

        for (int i = 0; i < tugas.length; i++) {

            do {

                System.out.print("Masukkan nilai tugas ke-" + (i + 1) + ": ");
                tugas[i] = input.nextDouble();
                if (tugas[i] < 0 || tugas[i] > 100) {
                    System.out.println("Nilai Tidak Valid");
                }

            } while (tugas[i] >= 0 || tugas[i] <= 100);
            
            System.out.println(tugas[i]);

        }

        for (int i = 0; i < tugas.length; i++) {
            totalTugas = totalTugas + tugas[i];
        }
        rataTugas = totalTugas / tugas.length;

        input.close();
        
        do {
            
        } while (condition);
    }
}

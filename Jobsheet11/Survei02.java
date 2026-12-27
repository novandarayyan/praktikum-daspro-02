import java.util.Scanner;

public class Survei02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] data = new int[10][6];
        double[] totalBaris = new double[10];
        double[] totalKolom = new double[6];
        double total = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Input jawaban responden ke-" + (i + 1) + " (skala 1-5):");
            for (int j = 0; j < 6; j++) {
                while (true) {
                    System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                    int jawaban = sc.nextInt();
                    if (jawaban >= 1 && jawaban <= 5) {
                        data[i][j] = jawaban;
                        totalBaris[i] += data[i][j];
                        totalKolom[j] += data[i][j];
                        total += data[i][j];
                        break;
                    } else {
                        System.out.println("Nilai harus antara 1 sampai 5. Silakan input ulang.");
                    }
                }
            }
            System.out.println();
        }

        System.out.println("=== RATA-RATA SETIAP RESPONDEN ===");
        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1) + ": " + (totalBaris[i] / 6));
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < 6; j++) {
            System.out.println("Pertanyaan ke-" + (j + 1) + ": " + (totalKolom[j] / 10));
        }

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata keseluruhan: " + (total / 60));

        sc.close();
    }
}
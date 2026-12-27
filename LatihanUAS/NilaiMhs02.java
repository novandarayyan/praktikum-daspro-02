
import java.util.Scanner;

public class NilaiMhs02 {

    public static double hitungNilaiAkhir(
            double kuis, double uts, double uas, double rataTugas) {

        double na = (0.35 * kuis) +
                    (0.15 * uts) +
                    (0.30 * uas) +
                    (0.20 * rataTugas);

        return na;
    }

    public static String tentukanStatus(double na) {

        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah = "y";

        while (tambah.equalsIgnoreCase("y")) {

            System.out.println("\n=== INPUT DATA MAHASISWA ===");

            System.out.print("Nama mahasiswa: ");
            String nama = input.nextLine();

            double kuis;
            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = input.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = input.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = input.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uas < 0 || uas > 100);

            double[] tugas = new double[5];
            double totalTugas = 0;

            for (int i = 0; i < tugas.length; i++) {

                do {
                    System.out.print("Nilai Tugas " + (i + 1) + " (0-100): ");
                    tugas[i] = input.nextDouble();

                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid!");
                    }

                } while (tugas[i] < 0 || tugas[i] > 100);

                totalTugas += tugas[i];
            }

            double rataTugas = totalTugas / tugas.length;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);

            String status = tentukanStatus(na);

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama         : " + nama);
            System.out.println("Rata-rata    : " + rataTugas);
            System.out.println("Nilai Akhir  : " + na);
            System.out.println("Status       : " + status);

            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            input.nextLine();

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = input.nextLine();
        }

        System.out.println("\n=== REKAPITULASI KELAS ===");
        System.out.println("Jumlah Mahasiswa    : " + jumlahMhs);
        System.out.println("Jumlah Lulus        : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus  : " + jumlahTidakLulus);

        input.close();
    }
}

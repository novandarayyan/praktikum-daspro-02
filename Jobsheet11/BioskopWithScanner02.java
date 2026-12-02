import java.util.Scanner;

public class BioskopWithScanner02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1/2/3): ");
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama:");
                        nama = input.nextLine();
                        System.out.print("Masukkan baris(1 - 4):");
                        baris = input.nextInt();
                        System.out.print("Masukkan kolom(1 - 2):");
                        kolom = input.nextInt();
                        input.nextLine();

                        if (baris >= 1 && baris <= penonton.length && kolom >= 1 && kolom <= penonton[0].length) {
                            penonton[baris - 1][kolom - 1] = nama;
                        } else {
                            System.out.println("Kursi tidak tersedia! Nomor baris (1-4) atau kolom (1-2) melebihi batas.");
                        }

                        penonton[baris - 1][kolom - 1] = nama;

                        System.out.println("Input penonton lain? (y/n): ");
                        pilihan = input.nextLine();

                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }

                        System.out.println();
                    }
                case 2:
                    System.out.println("\n--- Daftar Penonton ---");
                    for (int i = 0; i < penonton.length; i++) {
                        System.out.print("Baris ke-" + (i + 1) + ": ");
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isiKursi = (penonton[i][j] != null) ? penonton[i][j] : "***";
                            System.out.print(isiKursi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih, program selesai.");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan menu tidak valid. Silakan pilih 1, 2, atau 3.");
                    break;
            }
        }
    }
}

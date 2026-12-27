package Jobsheet12;

import java.util.Scanner;

public class Kafe02 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("===== MENU RESTO KAFE =====");
            System.out.println("1. Kopi Hitam - Rp 15,000");
            System.out.println("2. Cappuccino - Rp 20,000");
            System.out.println("3. Latte - Rp 22,000");
            System.out.println("4. Teh Tarik - Rp 12,000");
            System.out.println("5. Roti Bakar - Rp 10,000");
            System.out.println("6. Mie Goreng - Rp 18,000");
            System.out.println("==== ");
            System.out.println("Silakan pilih menu yang Anda inginkan.");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
    }

    public static int hitungTotalHarga02(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += (total * 30) / 100;
        } else if (!kodePromo.isEmpty()) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += (total * 10) / 100;
        }

        return diskon;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("Apakah member? (y/n): ");
        String status = input.nextLine();
        boolean isMember = status.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamKunjung = input.nextInt();

        Menu(nama, isMember, jamKunjung);

        int totalHarga = 0;
        String pesanLagi;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (1-6): ");
            int pilihanMenu = input.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = input.nextInt();
                totalHarga += hitungTotalHarga02(pilihanMenu, banyakItem);
            }

            input.nextLine();
            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            pesanLagi = input.nextLine();
        } while (pesanLagi.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo (kosongkan jika tidak ada): ");
        String kodePromo = input.nextLine();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - diskon;

        System.out.println("\nTotal harga: Rp" + totalHarga);
        System.out.println("Besar diskon: Rp" + diskon);
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);

        input.close();
    }
}
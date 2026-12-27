public class UASSesi5_Absen02 {
    static String[] pekan = { "Pekan 1", "Pekan 2", "Pekan 3", "Pekan 4" };
    static String[] tim = { "Garuda", "Elang", "Rajawali", "Merpati", "Kenari" };
    static char[][] hasil = {
            { 'M', 'S', 'K', 'M', 'S' },
            { 'S', 'M', 'M', 'K', 'S' },
            { 'M', 'M', 'S', 'K', 'M' },
            { 'K', 'M', 'M', 'S', 'M' }
    };
    static int[] poin = {0, 0, 0, 0, 0};

    static void tampilHasil() {
        System.out.println("HASIL PERTANDINGAN (M = menang, S = seri, K = kalah)");
        System.out.printf("%-10s", "");
        for (String t : tim) {
            System.out.printf("%-10s", t);
        }
        System.out.println();
        for (int i = 0; i < pekan.length; i++) {
            System.out.printf("%-10s", pekan[i]);
            for (int j = 0; j < tim.length; j++) {
                System.out.printf("%-10c", hasil[i][j]);
            }
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
        int q = 0, tertinggi = 0, terendah = 0;
        String timJuara = " ";

        for (int q = 0; q < 5; q++) 
            {for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

        if (hasil[i][j] = 'M') {
            poin[q] += 3;
         } else {break;}

        if (hasil[i][j] = 'S') {
            poin[q] += 1;
        } else {break;}

        if (hasil[i][j] = 'K') {
            poin[q] += 0;
        } else {break;}
                
            }
        }

        for (int i = 0; i < tim.length; i++) {
            if (poin[i] > tertinggi)
                tertinggi = poin[i];
                tim[i] = timJuara;
        }

            
        }
        System.out.println("===Klasemen Poin===");
        System.out.println("Garuda: " + poin[0]);
        System.out.println("Elang: " + poin[1]);
        System.out.println("Rajawali: " + poin[2]);
        System.out.println("Merpati: " + poin[3]);
        System.out.println("Kenari: " + poin[4]);
        System.out.println("Juara: " + timJuara + " dengan " + tertinggi + " poin");
    }

}

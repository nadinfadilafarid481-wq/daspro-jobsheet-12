import java.util.Scanner;
public class Pegawai_26 {
    static int cariJamTerbanyak(int[] jamKerja){
        int terbesar = jamKerja[0];
        for(int i= 1; i < jamKerja.length; i++){
            if (jamKerja[i] > terbesar){
                terbesar = jamKerja[i];
            }
        }
        return terbesar;
    }
    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5]; 
       
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int input;
                do {
                    System.out.print("  Jam kerja hari " + (j + 1) + ": ");
                    input = sc.nextInt();
                    if (input < 0 || input > 12) {
                        System.out.println("  Jam tidak valid, ulangi!");
                    }
                } while (input < 0 || input > 12);
                jam[i][j] = input;
            }
            sc.nextLine(); 
        }
        System.out.println("=== REKAP PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jam[i][j];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(total);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total jam kerja : " + total);
            System.out.println("Jam terbanyak   : " + terbanyak);
            System.out.println("Status          : " + status);
        }
        int[] totalPerHari = new int[5];
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[j] += jam[i][j];
            }
        }
        System.out.println("=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println();
        System.out.println("Hari dengan total jam tertinggi: hari " + (hariTertinggi + 1) + " (" + totalPerHari[hariTertinggi] + " jam)");
        sc.close();
    }

}
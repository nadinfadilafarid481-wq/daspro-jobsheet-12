import java.util.Scanner;
public class NilaiMhs26 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }
    static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    static double inputNilai(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("invalid, ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String tambah;

        System.out.println("REKAP NILAI MAHASISWA");
        do {
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis ,uts, uas;
            do{
                System.out.print(" nilai kuis :");
                kuis = sc.nextDouble();
                if(kuis <0 || kuis> 100){
                    System.out.println(" invalid , ulangi kembali");
                }
            }while (kuis < 0 || kuis > 100);
            do{
                System.out.print(" nilai uts :");
                uts = sc.nextDouble();
                if(kuis <0 || uts> 100){
                    System.out.println(" invalid , ulangi kembali");
                }
            }while (uts < 0 || uts > 100);
            do{
                System.out.print(" nilai uas :");
                uas = sc.nextDouble();
                if(uas <0 || uas> 100){
                    System.out.println(" invalid , ulangi kembali");
                }
            }while (uas < 0 || uas > 100);
            double[] nilaiTugas = new double[5];
            double totalTugas = 0;

            for (int i = 1; i < nilaiTugas.length; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : "+ nilaiAkhir);
            System.out.println("Status      : " + status);
            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.next();
            sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
}
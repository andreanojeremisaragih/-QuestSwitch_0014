import java.util.Scanner;

public class QuestSwiimport {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("sistem seleksi asdos");
        System.out.println("Masukkan nilai akhir (0 - 100) untuk setiap mata kuliah:");

        System.out.print("1. Struktur Data: ");
        double strukturData = input.nextDouble();

        System.out.print("2. Pemrograman Berorientasi Objek: ");
        double pbo = input.nextDouble();

        System.out.print("3. Basis Data: ");
        double basisData = input.nextDouble();

        System.out.print("4. Algoritma dan Pemrograman: ");
        double algoritma = input.nextDouble();

        System.out.print("5. Rekayasa Perangkat Lunak: ");
        double rpl = input.nextDouble();

        double rataRata = (strukturData + pbo + basisData + algoritma + rpl) / 5;

        double ipkSederhana = (rataRata / 100) * 4;

        String predikat;
        if (ipkSederhana >= 3.75) {
            predikat = "A (Sangat Baik)";
        } else if (ipkSederhana >= 3.50) {
            predikat = "AB (Baik Sekali)";
        } else if (ipkSederhana >= 3.00) {
            predikat = "B (Baik)";
        } else if (ipkSederhana >= 2.50) {
            predikat = "BC (Cukup)";
        } else {
            predikat = "C (Kurang)";
        }

        System.out.print(" HASIL PENILAIAN ");
        System.out.print("Nilai Rata-rata (IPK Sederhana): " + ipkSederhana);

        System.out.print("Predikat: " + predikat);



        
    }
}
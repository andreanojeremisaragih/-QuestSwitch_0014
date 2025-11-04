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
        System.out.printf("Nilai Rata-rata (IPK Sederhana):   ", ipkSederhana);

        System.out.print("Predikat: " + predikat);

        if (ipkSederhana >= 3.50) {
            System.out.println("\nAnda memenuhi syarat untuk melanjutkan seleksi Asisten Dosen.");
            System.out.println("Pilih mata kuliah yang ingin diajukan:");
            System.out.println("1. Struktur Data");
            System.out.println("2. Pemrograman Berorientasi Objek");
            System.out.println("3. Basis Data");
            System.out.println("4. Algoritma dan Pemrograman");
            System.out.println("5. Rekayasa Perangkat Lunak");

            System.out.print("Masukkan pilihan (1-5): ");
            int pilihan = input.nextInt();

            double nilaiPilihan = 0;
            String namaMK = "";

            switch (pilihan) {
                case 1:
                    nilaiPilihan = strukturData;
                    namaMK = "Struktur Data";
                    break;
                case 2:
                    nilaiPilihan = pbo;
                    namaMK = "Pemrograman Berorientasi Objek";
                    break;
                case 3:
                    nilaiPilihan = basisData;
                    namaMK = "Basis Data";
                    break;
                case 4:
                    nilaiPilihan = algoritma;
                    namaMK = "Algoritma dan Pemrograman";
                    break;
                case 5:
                    nilaiPilihan = rpl;
                    namaMK = "Rekayasa Perangkat Lunak";
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
                    input.close();
                    return;

            }

            if (nilaiPilihan >= 75) {
                System.out.println(
                        " Selamat! Anda dinyatakan *eligible* menjadi Asisten Dosen untuk mata kuliah " + namaMK + ".");
            } else {
                System.out.println(" Maaf, nilai Anda pada mata kuliah " + namaMK + " (" + nilaiPilihan
                        + ") belum memenuhi syarat (<75).");
            }

        } else {
            System.out.println("/nAnda belum memenuhi syarat untuk mengikuti seleksi Asisten Dosen.");
            System.out.println("Predikat minimal yang diperlukan adalah A (Sangat Baik) atau AB (Baik Sekali).");
        }

        input.close();

    }
}

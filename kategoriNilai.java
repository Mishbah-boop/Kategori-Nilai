import java.util.Scanner;

public class kategoriNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("--------------------------");
        System.out.println("Masukan Nilai Kamu: ");
        System.out.println("--------------------------");
        int nilai = input.nextInt();

        if (nilai >= 96 && nilai <= 100) {
            System.out.println("Kriteria: Sangat Baik (A+)");
        } else if (nilai >= 91 && nilai <= 95) {
            System.out.println("Kriteria: Sangat Baik (A-) ");
        } else if (nilai >= 86 && nilai <= 90) {
            System.out.println("Kriteria: Baik (B+)");
        } else if (nilai >= 81 && nilai <= 85) {
            System.out.println("Kriteria: Baik (B)");
        } else if (nilai >= 75 && nilai <= 80) {
            System.out.println("Kriteria: Baik (B-)");
        } else if (nilai >= 70 && nilai <= 74) {
            System.out.println("Kriteria: Cukup (C+)");
        } else if (nilai >= 65 && nilai <= 69) {
            System.out.println("Kriteria: Cukup (C)");
        } else if (nilai >= 64 && nilai <= 60) {
            System.out.println("Kriteria: Cukup (C-)");
        } else if (nilai >= 55 && nilai <= 59) {
            System.out.println("Kriteria: Kurang (D+)");
        } else if (nilai >= 0 && nilai <= 54)
            System.out.println("Kriteria: Kurang (D)");

    }

}

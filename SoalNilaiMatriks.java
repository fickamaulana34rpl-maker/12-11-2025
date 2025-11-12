import java.util.Scanner;

public class SoalNilaiMatriks {
    // 3 12 13 4 1 3 5 
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int matriksNilai[][] = {
            {3,12,13},
            {4,1,3},
            {5,8,2}
        }; 
        System.out.println("Masukkan jumlah baris matriks:");
        int baris = input.nextInt();
        System.out.println("Masukkan jumlah kolom matriks:");
        int kolom = input.nextInt();
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasilPenjumlahan = new int[baris][kolom];
        System.out.println("Masukkan elemen-elemen matriks A:");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolom; j++){
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriksA[i][j] = input.nextInt();
            }
        }

        System.out.println("Matriks=");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolom; j++){
                System.out.print(matriksA[i][j]);
                if (j < kolom - 1) System.out.print(" ");
            }
            System.out.println();
        }

        input.close();
    }
}


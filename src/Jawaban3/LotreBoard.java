package Jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;
    private int kotakAmanTerbuka;

    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
        kotakAmanTerbuka = 0;

        // Inisialisasi papan dengan bintang
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0; // 0 = aman
            }
        }
    }

    public void generateBoard() {
        Random rand = new Random();
        int bomDitempatkan = 0;

        // Tempatkan 2 bom secara acak (angka 1 = bom)
        while (bomDitempatkan < 2) {
            int row = rand.nextInt(4);
            int col = rand.nextInt(5);

            if (data[row][col] != 1) {
                data[row][col] = 1;
                bomDitempatkan++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        // Validasi batas input
        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Tebakan diluar batas papan!");
            return true; // Tetap true agar game tidak selesai karena typo
        }

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            board[row][col] = 'X';
            return false; // Terkena bom
        } else {
            board[row][col] = 'O';
            kotakAmanTerbuka++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isGameOver() {
        // Game menang jika 18 kotak aman terbuka (total 20 kotak - 2 bom)
        return kotakAmanTerbuka == 18;
    }
}
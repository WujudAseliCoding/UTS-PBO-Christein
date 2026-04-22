package Jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard game = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        game.generateBoard();
        game.displayBoard();

        boolean masihBermain = true;

        while (masihBermain) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int baris = scanner.nextInt();
            int kolom = scanner.nextInt();

            boolean isAman = game.guess(baris, kolom);

            if (!isAman) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                game.displayBoard();
                masihBermain = false;
            } else {
                if (game.isGameOver()) {
                    System.out.println("Selamat anda menang");
                    game.displayBoard();
                    masihBermain = false;
                } else {
                    game.displayBoard();
                }
            }
        }

        scanner.close();
    }
}
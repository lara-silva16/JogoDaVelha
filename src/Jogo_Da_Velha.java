import java.util.Random;
import java.util.Scanner;

public class Jogo_Da_Velha {

    static char[][] tabuleiro = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char jogador = 'X';
        char computador = 'O';

        while (true) {

            exibirTabuleiro();

            System.out.print("Escolha uma posição (1-9): ");
            char posicao = sc.next().charAt(0);

            if (!jogar(posicao, jogador)) {
                System.out.println("Posição inválida!");
                continue;
            }

            if (verificarVitoria(jogador)) {
                exibirTabuleiro();
                System.out.println("Você venceu!");
                break;
            }

            if (tabuleiroCheio()) {
                exibirTabuleiro();
                System.out.println("Empate!");
                break;
            }

            char cpu;

            do {
                cpu = (char) ('1' + random.nextInt(9));
            } while (!jogar(cpu, computador));

            System.out.println("Computador jogou.");

            if (verificarVitoria(computador)) {
                exibirTabuleiro();
                System.out.println("Computador venceu!");
                break;
            }

            if (tabuleiroCheio()) {
                exibirTabuleiro();
                System.out.println("Empate!");
                break;
            }
        }

        sc.close();
    }

    public static void exibirTabuleiro() {

        System.out.println();

        System.out.println(" " + tabuleiro[0][0] + " | " + tabuleiro[0][1] + " | " + tabuleiro[0][2]);
        System.out.println("---+---+---");
        System.out.println(" " + tabuleiro[1][0] + " | " + tabuleiro[1][1] + " | " + tabuleiro[1][2]);
        System.out.println("---+---+---");
        System.out.println(" " + tabuleiro[2][0] + " | " + tabuleiro[2][1] + " | " + tabuleiro[2][2]);

        System.out.println();
    }

    public static boolean jogar(char posicao, char simbolo) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (tabuleiro[i][j] == posicao) {
                    tabuleiro[i][j] = simbolo;
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean verificarVitoria(char jogador) {

        for (int i = 0; i < 3; i++) {

            if (tabuleiro[i][0] == jogador &&
                    tabuleiro[i][1] == jogador &&
                    tabuleiro[i][2] == jogador)
                return true;

            if (tabuleiro[0][i] == jogador &&
                    tabuleiro[1][i] == jogador &&
                    tabuleiro[2][i] == jogador)
                return true;
        }

        if (tabuleiro[0][0] == jogador &&
                tabuleiro[1][1] == jogador &&
                tabuleiro[2][2] == jogador)
            return true;

        if (tabuleiro[0][2] == jogador &&
                tabuleiro[1][1] == jogador &&
                tabuleiro[2][0] == jogador)
            return true;

        return false;
    }

    public static boolean tabuleiroCheio() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (tabuleiro[i][j] != 'X' && tabuleiro[i][j] != 'O')
                    return false;
            }
        }

        return true;
    }
}

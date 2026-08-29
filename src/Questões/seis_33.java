package Questões;

import java.security.SecureRandom;
import java.util.Scanner;

public class seis_33 {

    private static final SecureRandom randomNumbers = new SecureRandom();
    private static final Scanner input = new Scanner(System.in);

    private enum Status { CONTINUE, WON, LOST };

    private static int bankBalance = 1000;
    private static final int SNAKE_EYES = 2;
    private static final int TREY = 3;
    private static final int SEVEN = 7;
    private static final int YO_LEVEN = 11;
    private static final int BOX_CARS = 12;

    public static void main(String[] args) {

        // Loop principal do Cassino (O jogador joga enquanto tiver dinheiro)
        while (bankBalance > 0) {
            System.out.println("\nSaldo atual: $" + bankBalance);
            System.out.print("Digite o valor da sua aposta: ");

            // Usando int para ficar igual ao tipo do bankBalance
            int aposta = input.nextInt();

            // Validação da Aposta (Prende o usuário se apostar errado)
            while (aposta <= 0 || aposta > bankBalance) {
                System.out.print("Aposta inválida! Digite um valor entre 1 e " + bankBalance + ": ");
                aposta = input.nextInt();
            }

            // === O JOGO DE CRAPS COMEÇA AQUI ===
            int myPoint = 0;
            Status gameStatus;
            int sumOfDice = rollDice();

            // Lógica da primeira jogada
            switch (sumOfDice) {
                case SEVEN:
                case YO_LEVEN:
                    gameStatus = Status.WON;
                    break;
                case SNAKE_EYES:
                case TREY:
                case BOX_CARS:
                    gameStatus = Status.LOST;
                    break;
                default:
                    gameStatus = Status.CONTINUE;
                    myPoint = sumOfDice;
                    System.out.printf("Point is %d%n", myPoint);
                    break;
            }

            // Lógica das jogadas seguintes (se o jogo continuou)
            while (gameStatus == Status.CONTINUE) {
                sumOfDice = rollDice();

                if (sumOfDice == myPoint) {
                    gameStatus = Status.WON;
                } else if (sumOfDice == SEVEN) {
                    gameStatus = Status.LOST;
                }
            }

            // === FIM DA PARTIDA: A HORA DO PAGAMENTO ===
            if (gameStatus == Status.WON) {
                System.out.println("Player wins!");
                bankBalance += aposta; // Ganhou, soma o dinheiro!
            } else {
                System.out.println("Player loses!");
                bankBalance -= aposta; // Perdeu, desconta o dinheiro!
            }
        }

        // Se saiu do laço gigante, é porque o bankBalance virou zero.
        System.out.println("\nDesculpe. Você faliu!");
    }

    // O método de rolar os dados permanece perfeito, fora do main
    public static int rollDice() {
        int die1 = 1 + randomNumbers.nextInt(6);
        int die2 = 1 + randomNumbers.nextInt(6);
        int sum = die1 + die2;
        System.out.printf("Player rolled %d + %d = %d%n", die1, die2, sum);
        return sum;
    }
}
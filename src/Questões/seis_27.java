package Questões;

import java.util.Scanner;

public class seis_27 {

    // Método que calcula o MDC e devolve o valor
    public static int euclides(int a, int b) {

        // Enquanto o 'b' não virar zero, o ciclo continua
        while (b != 0) {
            int resto = a % b; // Passo 1: Calcula o resto

            a = b;             // Passo 2: 'b' vira o novo 'a'
            b = resto;         // Passo 3: 'resto' vira o novo 'b'
        }

        // Quando o laço termina (b == 0), o 'a' guarda o resultado do MDC
        return a;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        int n1 = input.nextInt();

        System.out.println("Digite o segundo número:");
        int n2 = input.nextInt();

        int mdc = euclides(n1, n2);
        System.out.println("O Máximo Divisor Comum (MDC) é: " + mdc);
    }
}
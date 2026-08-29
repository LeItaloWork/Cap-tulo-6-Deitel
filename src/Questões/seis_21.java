package Questões;

import java.util.Scanner;

public class seis_21 {

    // a) Método para calcular o quociente inteiro
    public static int quocienteint(int a, int b){
        return a / b; // Como a e b são 'int', o Java já descarta as casas decimais
    }

    // b) Método para calcular o resto
    public static int restoint(int a, int b){
        return a % b;
    }

    // c) Método para separar os dígitos e imprimir
    public static void displayDigits(int numero){
        // Encontrando qual é o divisor inicial (ex: 10000, 1000, 100)
        int divisor = 1;
        while (numero / divisor >= 10) {
            divisor = divisor * 10;
        }

        // Loop para extrair dígito por dígito
        while (divisor > 0) {
            int digito = quocienteint(numero, divisor); // Pega o primeiro dígito
            System.out.print(digito + "  ");            // Imprime com dois espaços

            numero = restoint(numero, divisor);         // Atualiza o número com o resto
            divisor = quocienteint(divisor, 10);        // Corta um zero do divisor (ex: de 1000 vira 100)
        }
        System.out.println(); // Pula linha no final
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número inteiro (ex: 4562): ");
        int numeroDigitado = input.nextInt();

        System.out.print("Dígitos separados: ");
        displayDigits(numeroDigitado);
    }
}
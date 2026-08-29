package Questões;

import java.util.Scanner;

public class seis_14 {

    // Mudei o 'exponent' para 'int', pois o expoente deve ser inteiro
    public static double integerPower(double base, int exponent) {
        double result = 1;

        // Multiplica a base por ela mesma 'exponent' vezes
        for (int counter = 1; counter <= exponent; counter++) {
            result = result * base;
        }

        return result; // Devolve a resposta final
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a base (ex: 3,5): ");
        double put = input.nextDouble();

        System.out.println("Digite o expoente (número inteiro, ex: 4): ");
        int put1 = input.nextInt(); // Lendo como inteiro

        // Forma correta de pegar o retorno da função e imprimir
        double respostaFinal = integerPower(put, put1);
        System.out.println("O resultado é: " + respostaFinal);

    }
}
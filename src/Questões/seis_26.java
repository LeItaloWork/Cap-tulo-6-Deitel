package Questões;

import java.util.Scanner;

public class seis_26 {
    public static int inverte(int invet){
        int numeroinvertido=0;
        while(invet>0){
            int ultimodigito=invet%10;
            numeroinvertido = (numeroinvertido * 10) + ultimodigito;
            invet=invet/10;
        }
        return numeroinvertido;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite um número para inverter (ex: 7631): ");
        int numeroDigitado = input.nextInt();

        // Chama o método e guarda o resultado
        int resultado = inverte(numeroDigitado);

        System.out.println("O número invertido é: " + resultado);
    }
}

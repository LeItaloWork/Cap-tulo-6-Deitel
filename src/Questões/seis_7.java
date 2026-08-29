package Questões;
import java.util.Scanner;

import static java.lang.Math.abs;

public class seis_7 {
    public static void main(String[] args){
        Scanner leitor= new Scanner (System.in);
        System.out.println("Digite o valor: ");
        double result = leitor.nextDouble();

        System.out.println("Resultado: "+ abs(result) );
        System.out.println("Resultado: "+ Math.floor(result) );
        System.out.println("Digite o valor: ");
        double result1 = leitor.nextDouble();
        System.out.println("Resultado: "+ abs(result1) );
        System.out.println("Resultado: "+ Math.ceil(result1) );
        System.out.println("Digite o valor: ");
        double result2 = leitor.nextDouble();
        System.out.println("Resultado: "+ Math.abs(result2) );
        System.out.println("Resultado: "+ Math.ceil(result2) );
        System.out.println("Resultado: "+ Math.ceil(-Math.abs(-8+Math.floor(-5.5))) );






    }
}

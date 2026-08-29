package Questões;

import java.util.Scanner;

public class seis_23 {

     static double min3(double a , double b, double c){
        double d = Math.min(a,b);
        return Math.min(d,c);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println(("Digite um valor:"));
        double a = input.nextDouble();
        System.out.println(("Digite um valor:"));
        double b = input.nextDouble();
        System.out.println(("Digite um valor:"));
        double c = input.nextDouble();
        double resultado = min3(a,b,c);
        System.out.println(resultado);

    }

}

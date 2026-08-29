package Questões;

import java.util.Scanner;

public class seis_17 {
    public static boolean isEven(int par){
        if(par%2==0){
            return true;

        }
        return false;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o valor para ver se é par: ");
        int ca = input.nextInt();
        boolean resultado = isEven(ca);
        System.out.println("Resultado: "+ resultado);
    }

}

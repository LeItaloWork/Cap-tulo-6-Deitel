package Questões;

import java.util.Scanner;

public class seis_16 {
            public static boolean isMultiple(int met1, int met2){
                boolean result= false;
                if (met2%met1==0){
                    result=true;
                }
                return result;
            }

            public static void main(String[] args){
                Scanner input = new Scanner(System.in);
                System.out.println("Digite um n inteiro: ");
                int nu = input.nextInt();
                System.out.println("Digite outro n inteiro: ");
                int nu1 = input.nextInt();
                boolean resultado = isMultiple(nu,nu1);
                System.out.println("Resultado se o segundo número é múltiplo do primeiro: "+ resultado);
            }


}

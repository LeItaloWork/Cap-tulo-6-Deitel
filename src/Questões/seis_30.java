package Questões;

import java.security.SecureRandom;
import java.util.Scanner;

public class seis_30 {
    private static boolean continua=false;
    public static void adivinhe(){
        Scanner input = new Scanner(System.in);
        SecureRandom Randomnumbers = new SecureRandom();
        System.out.println("Adivinhe um número de 1 a 1000: ");
        int check = input.nextInt();
        int result = 1+Randomnumbers.nextInt(1000);
        while(continua){

            if(check==result){
                System.out.println("acertou");
            }
            else{
                System.out.println("Erro");
                if (check<result){
                    System.out.println("Muito baixo");
                }
                else{
                    System.out.println("Muito alto");
                }
            }
            System.out.println("Deseja continuar jogando: ");
            continua= input.nextBoolean();
        }
        System.out.println("Até mais!");


    }


    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("QUer jogar:");
        continua= input.nextBoolean();
        if (continua){
            adivinhe();
        }
        else{
            System.out.println("Até mais");
        }
    }

}

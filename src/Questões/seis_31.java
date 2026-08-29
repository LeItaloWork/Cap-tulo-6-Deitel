package Questões;

import java.security.SecureRandom;
import java.util.Scanner;

public class seis_31 {
    private static boolean continua=false;
    public static void adivinhe(){
        Scanner input = new Scanner(System.in);
        SecureRandom Randomnumbers = new SecureRandom();
        System.out.println("Adivinhe um número de 1 a 1000: ");
        int check = input.nextInt();
        int result = 1+Randomnumbers.nextInt(1000);
        int counter=0;
        while(continua){

            if(check==result){
                System.out.println("acertou");
            }
            else{
                System.out.println("Erro");
                if (check<result){
                    System.out.println("Muito baixo");
                    counter+=1;
                }
                else{
                    System.out.println("Muito alto");
                    counter+=1;
                }
            }
            if (counter>10){
                System.out.println("You can do better them this!");
            }
            if (counter>10){
                System.out.println("You can do better them this!");
            }
            System.out.println("digite outro número:");
            check = input.nextInt();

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

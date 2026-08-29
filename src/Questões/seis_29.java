package Questões;

import java.security.SecureRandom;
import java.util.Scanner;

public class seis_29 {

    private static boolean Tosscoin =false;

    private static void caraoucoroa(){
        int result=0;
        int result1=0;
        int check = 0;
        while(Tosscoin!=false){
            Scanner input = new Scanner(System.in);
            System.out.println("Veja o resultado do cara ou coroa, HEADS or TAILS" );
            SecureRandom Randomnumbers = new SecureRandom();
            check = 1+Randomnumbers.nextInt(2);
            if(check==2){
                System.out.println("CARA");
                result+=1;
            }
            else{
                System.out.println("COROA");
                result1+=1;
            }
            System.out.println("Deseja continuar jogando true ou false: ");
            Tosscoin = input.nextBoolean();
        }
        System.out.println("Quantidade de caras: "+ result);
        System.out.println("Quantidade de coroas: "+ result1);

    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Deseja jogar cara ou coroa: ");
        Tosscoin = input.nextBoolean();
        if (Tosscoin==true){
            caraoucoroa();
        }

    }
}

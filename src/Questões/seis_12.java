package Questões;

import java.security.SecureRandom;

public class seis_12 {
    public static void main(String[] args){
        SecureRandom randomNumbers = new SecureRandom();
        int face = 1+randomNumbers.nextInt(2);
        System.out.println(face);
        int face1 = 1+randomNumbers.nextInt(100);
        System.out.println(face1);
        int face2 =randomNumbers.nextInt(10);
        System.out.println(face2);
        int face3 =1000+randomNumbers.nextInt(113);
        System.out.println(face3);
        int face4 =-1+randomNumbers.nextInt(2);
        System.out.println(face4);
        int face5 =-3+randomNumbers.nextInt(15);
        System.out.println(face5);
    }
}

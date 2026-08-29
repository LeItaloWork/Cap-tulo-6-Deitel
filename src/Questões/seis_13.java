package Questões;

import java.security.SecureRandom;

public class seis_13 {
    public static void main(String[] args){
        SecureRandom randomNumbers = new SecureRandom();
        int face =2 + 2 * randomNumbers.nextInt(5);
        System.out.println(face);

        int face1 =3 + 2 * randomNumbers.nextInt(5);
        System.out.println(face1);

        int face2 =6 + 4 * randomNumbers.nextInt(5);
        System.out.println(face2);

    }
}

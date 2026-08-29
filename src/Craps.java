/*
import java.security.SecureRandom;

public class RandomIntegers{
    public static void main(String[] args){
        SecureRandom  randomNumbers = new SecureRandom();
        for (int counter = 1; counter <=20;counter++){
            int face= 1 + randomNumbers.nextInt(6);
            System.out.printf("%d ", face);
            if (counter %5 ==0)
                System.out.println();

        }
    }
}

 */







/*


import java.security.SecureRandom;
public class RollDie{
    public static void main(String[] args){
        SecureRandom randomNumbers = new SecureRandom();
        int frequency1 = 0;
        int frequency2 = 0;
        int frequency3 = 0;
        int frequency4 = 0;
        int frequency5 = 0;
        int frequency6 = 0;

        for (int roll = 1;roll <= 6000000; roll++){
            int face =  1 + randomNumbers.nextInt(6);
            switch(face){
                case 1:
                ++frequency1;
                break;

                case 2:
                    ++frequency2;
                    break;
                case 3:
                    ++frequency3;
                    break;
                case 4:
                    ++frequency4;
                    break;
                case 5:
                    ++frequency5;
                    break;
                case 6:
                    ++frequency6;
                    break;

            }
        }

        System.out.println("Face\tFrequency");
        System.out.printf("1\t%d%n2\t%d%n3\t%d%n4\t%d%n5\t%d%n6\t%d%n",frequency1,frequency2,frequency3,
                frequency4,frequency5,frequency6);


    }
}

 */



import java.security.SecureRandom;

public class Craps {
    private static final SecureRandom randomNumbers = new SecureRandom();

    private enum Status { CONTINUE, WON, LOST };
    private static final int SNAKE_EYES = 2;
    private static final int TREY = 3;
    private static final int SEVEN = 7;
    private static final int YO_LEVEN = 11;
    private static final int BOX_CARS = 12;

    // 1. Corrigido para "public"
    public static void main(String[] args) {
        int myPoint = 0;
        Status gameStatus;
        int sumOfDice = rollDice();

        switch (sumOfDice) {
            case SEVEN:
            case YO_LEVEN:
                gameStatus = Status.WON;
                break;
            case SNAKE_EYES:
            case TREY:
            case BOX_CARS:
                gameStatus = Status.LOST;
                break;
            default:
                gameStatus = Status.CONTINUE;
                // 3. Corrigido o "s" minúsculo
                myPoint = sumOfDice;
                System.out.printf("Point is %d%n", myPoint);
                break;
        }

        while (gameStatus == Status.CONTINUE) {
            // 4. Corrigido de "==" para "="
            sumOfDice = rollDice();

            if (sumOfDice == myPoint) {
                gameStatus = Status.WON;
            } else {
                if (sumOfDice == SEVEN) {
                    gameStatus = Status.LOST;
                }
            }
        }

        if (gameStatus == Status.WON) {
            System.out.println("Player wins");
        } else {
            System.out.println("Player loses");
        }

    } // 2. O método main() termina aqui!

    // O método rollDice() agora está fora do main()
    public static int rollDice() {
        int die1 = 1 + randomNumbers.nextInt(6);
        int die2 = 1 + randomNumbers.nextInt(6);
        int sum = die1 + die2;
        System.out.printf("Player rolled %d + %d = %d%n", die1, die2, sum);
        return sum;
    }
}



/*

public class Scope{
    private static int x=1;
    public static void main(String[] args){
        int x=5;
        System.out.printf("local x in  main is %d%n",x);
        useLocalVariable();
        useField();
        useLocalVariable();
        useField();
        System.out.printf("%nlocal x in main is %d%n",x);
    }

    public static void useLocalVariable(){
        int x =25;
        System.out.printf("%nlocal x on entering method useLOcalVariable is %d%n",x);
        ++x;
        System.out.printf("local x before exiting method useLocalVariable i s %d%n",x);

    }
    public static void useField(){
        System.out.printf("%nfield x on entering method useField is %d%n",x);
        x*=10;
        System.out.printf("field x before exiting method useField is %d%n",x);
    }


}

 */


/*
public class MethodOverload {
    public static void main(String[] args) {
        // %d is used for the integer result
        System.out.printf("Square of integer 7 is %d%n", square(7));

        // %f is used for the double result
        System.out.printf("Square of double 7.5 is %f%n", square(7.5));
    }

    public static int square(int intValue) {
        // Changed %f to %d, and updated the text
        System.out.printf("%nCalled square with int argument: %d%n", intValue);

        // Changed + to * for squaring
        return intValue * intValue;
    }

    public static double square(double doubleValue) {
        // Added the missing doubleValue argument at the end
        System.out.printf("%nCalled square with double argument: %f%n", doubleValue);

        return doubleValue * doubleValue;
    }
}

 */
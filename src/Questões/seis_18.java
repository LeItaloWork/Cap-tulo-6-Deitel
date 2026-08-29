package Questões;

public class seis_18 {
    public static void squareOfAsterisks(int side){
        for(int counter=1;counter<=side;counter++){
            for(int linha=1;linha<=side;linha++){
                System.out.print("*");

            }
            System.out.println();

        }
    }

    public static void main(String[] args){
        int x =5;
        squareOfAsterisks(x);
    }

}

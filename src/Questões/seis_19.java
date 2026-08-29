package Questões;

public class seis_19 {
    public static void efillCharacter(int side){
        for (int linha=1;linha<=side;linha++){
            for(int coluna=1;coluna<=side;coluna++){
                System.out.print("#");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int x=7;
        efillCharacter(x);
    }

}

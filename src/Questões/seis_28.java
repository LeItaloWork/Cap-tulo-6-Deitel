package Questões;

import java.util.Scanner;

public class seis_28 {

    public static int qualityPoints(int media){
        int nota = 0;
        if (media >60){
            if(media>=69){
                    nota=1;
                    if (media>=79){
                        nota=2;
                        if (media >=89){
                            nota=3;
                            if (media >=100){
                                nota=4;
                            }
                        }
                    }

            }
        }

        return nota;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a media de 0 a 100: ");
        int nota = input.nextInt();
        int result= qualityPoints(nota);
        System.out.println("Nota final: "+result);
    }
}

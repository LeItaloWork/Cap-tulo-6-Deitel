package Questões;

import java.util.Scanner;

public class seis_8 {
    public static double CalculateCharges(double horas){
        double cobran= 0;
        if (horas>3){
             cobran = 2 + horas*0.5;
            if (cobran>10){
                cobran=10;
            }
        }
        else{
             cobran = 2;
        }
        return cobran;

    }

    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite as horas que seu carro ficou: ");
        double horas= leitor.nextDouble();
        System.out.println("Valor a ser cobrado é: "+ CalculateCharges(horas));
    }

}

package Questões;

import java.util.Scanner;
import java.lang.Math;

public class seis_15 {
    public static double hypotenuse(double side1,double side2){
        double hypot = Math.sqrt((Math.pow(side1,2) + Math.pow(side2,2)));
        return hypot;
    }

    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.println("Digite um dos lados: ");
        double side1 = input.nextDouble();
        System.out.println("Digite um dos lados: ");
        double side2 = input.nextDouble();
        double result = hypotenuse(side1,side2);
        System.out.println("A hipotenusa é: "+ result+ " de lados "+ side1+ " e "+ side2+".");
    }

}

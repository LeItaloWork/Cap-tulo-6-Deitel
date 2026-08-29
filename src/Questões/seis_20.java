package Questões;

import java.util.Scanner;

public class seis_20 {
    public static double circleArea(double raio){
        return Math.PI*Math.pow(raio,2);
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o raio: ");
        double raio = input.nextDouble();
        double area = circleArea(raio);
        System.out.print(area);
    }



}

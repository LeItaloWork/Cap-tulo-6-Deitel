package Questões;

import java.util.Scanner;

public class seis_32 {
    public static double distance(double x1,double x2,double y1, double y2){
        double distancia=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        return distancia;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o valor de x2: ");
        double x2 = input.nextDouble();
        System.out.println("Digite o valor de x1: ");
        double x1 = input.nextDouble();
        System.out.println("Digite o valor de y2: ");
        double y2 = input.nextDouble();
        System.out.println("Digite o valor de y1: ");
        double y1 = input.nextDouble();
        double resultado = distance(x1,x2,y1,y2);
        System.out.printf("Distância: %.2f%n", resultado);


    }
}

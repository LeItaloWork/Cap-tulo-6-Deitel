package Questões;

import java.util.Scanner;

public class seis_22 {
    public static double celsius(double fha){
        return (5.0/9.0)*(fha-32);
    }
    public static double fahrenheit(double cel){
        return (9.0/5.0)*cel+32;
    }
    public static  void displaytemperature(double f ,double c){
        System.out.println("Temperatura em celcius: "+celsius(f));
        System.out.println("Temperatura em Fahrenheit: "+fahrenheit(c));
    }

    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a temperatura em celsius");
        double c = input.nextDouble();
        System.out.println(("Digite a temperatura em fahrenheit"));
        double f = input.nextDouble();
        displaytemperature(f,c);
    }





}

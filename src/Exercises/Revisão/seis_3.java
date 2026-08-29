package Exercises.Revisão;

import static java.lang.Math.abs;
import static java.lang.Math.ceil;


public class seis_3 {
    public static void main(String[] args){
        double x =-32.55;
        int k= 0;
        int t = 1;
        double y = 72.15;
        System.out.println("Resultado valor absoluto: "+ abs(x));
        System.out.println("Resultado valor arredondado de x para inteiro menor: "+ Math.ceil(x));
        System.out.println("Resultado: "+ Math.cos(x));
        System.out.println("Resultado: "+ Math.exp(x));
        System.out.println("Resultado: "+ Math.floor(x));
        System.out.println("Resultado: "+ Math.log(x));
        System.out.println("Resultado: "+ Math.max(x,y));
        System.out.println("Resultado: "+ Math.min(x,y));
        System.out.println("Resultado: "+ Math.pow(x,t));
        System.out.println("Resultado: "+ Math.sin(x));
        System.out.println("Resultado: "+ Math.sqrt(y));
        System.out.println("Resultado: "+ Math.tan(x));
    }
}

package Questões;
import static java.lang.Math.abs;
public class seis_10 {
    public static void main(String[] args){
        double x= 143.545643;
        roundToInteger(x);
        roundToHundreths(x);
        roundToThousandths(x);
    }

    public static void roundToInteger(double number){
        System.out.println(Math.floor(number));
    }

    public static void roundToTenths(double number){
        System.out.println(Math.floor(number*10+0.5)/10);
    }

    public static void roundToHundreths(double number){
        System.out.println(Math.floor(number*100+0.5)/100);
    }
    public static void roundToThousandths(double number){
        System.out.println(Math.floor(number*1000+0.5)/1000);
    }



}

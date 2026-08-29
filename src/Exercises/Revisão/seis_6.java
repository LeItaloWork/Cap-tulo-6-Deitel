package Exercises.Revisão;
import java.util.Scanner;
public class seis_6 {
    public static double sphereVolume(double radius){
        double volume = (4/3)*Math.PI*Math.pow(radius,3);
        return volume;

    }

    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        double radius=0;
        System.out.printf("Digite o valor do raio: ");
        radius = leitor.nextDouble();
        System.out.println("Resultado: "+sphereVolume(radius));
    }

}

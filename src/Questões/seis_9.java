package Questões;
import java.util.Scanner;

public class seis_9 {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        double y = 0;
        double op =1;
        while(true){
            System.out.println("Digite o valor para ser arrendondado ou zero para sair: ");
            op= leitor.nextDouble();
            if (op==0){
                System.out.println("Saindo");
                break;
            }
            y=Math.floor(op+0.5);
            System.out.println("Resultado: "+y);
        }
    }
}

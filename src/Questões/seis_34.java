package Questões;

public class seis_34 {
    public static void converte(){
        System.out.println("Decimal\t\tBinário\t\tOctal\t\tHexadecimal");
        System.out.println("-----------------------------------------------------------");
        for(int counter=1;counter<=256;counter++){
            String binario = Integer.toBinaryString(counter);
            String octal =Integer.toOctalString(counter);
            String hexa =Integer.toHexString(counter);
            System.out.printf("%d\t\t%s\t\t%o\t\t%x%n", counter, binario, counter, counter);
            System.out.println();

        }
    }

    public static void main(String[] args){
        converte();
    }


}

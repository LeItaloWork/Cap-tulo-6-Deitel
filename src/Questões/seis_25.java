package Questões;

public class seis_25 {
    public static boolean eprimo(int primo){
        int n=0;
        for(int counter=1;counter<=primo;counter++){
            if (primo%counter==0){
                n+=1;
            }
        }
        if (n<=2){
            return true;
        }

        return false;
    }

    public static void main(String[] args){
        for (int counter=1;counter<=10000;counter++){
            boolean resultado= eprimo(counter);
            if (resultado==true){
                System.out.println("Resultado se "+ counter+" é primo: "+ resultado);
            }

        }

    }

}

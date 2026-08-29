package Questões;

public class seis_24 {

    // Método que verifica se UM número é perfeito e retorna true ou false
    public static boolean isPerfect(int number) {
        int somaDivisores = 0;

        // Loop para achar os divisores (vai do 1 até o número anterior a ele)
        for (int i = 1; i < number; i++) {

            // Se o resto da divisão for zero, 'i' é um divisor válido!
            if (number % i == 0) {
                somaDivisores += i; // Guarda esse divisor na soma
            }
        }

        // Se no final a soma for igual ao número, devolve true
        return (somaDivisores == number);
    }

    public static void main(String[] args) {
        System.out.println("Buscando números perfeitos entre 1 e 1000:\n");

        // Loop de 1 até 1000 testando cada número
        for (int n = 1; n <= 1000; n++) {

            // Se o método responder true, a gente imprime!
            if (isPerfect(n)) {
                System.out.println(n + " é um número perfeito!");
            }
        }
    }
}
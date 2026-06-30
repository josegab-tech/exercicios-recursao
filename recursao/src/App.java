import java.util.Scanner;

public class App {
    
    // Método para calcular a potência de forma recursiva
    static int potencia(int base, int exp){
        if(exp == 0)
            return 1;
        else
            return base * potencia(base, exp - 1);
    }

    // Método para calcular o fatorial com prints de acompanhamento (recursivo)
    static int fatorialComentado(int n){
        System.out.println("fat(" + n + ")");
        if(n == 0){
            System.out.println("Caso base\n 1");
            return 1;
        }
        
        int retorno = n * fatorialComentado(n - 1);
        System.out.println("Instacia fat(" + n + ")=" + retorno);
        return retorno;
    }

    // Método principal de execução
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        
        System.out.println("Entre com um valor");
        int num = leia.nextInt();
        
        System.out.println("Fatorial:" + fatorialComentado(num));
        
        leia.close();
    }
}
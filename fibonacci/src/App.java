import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        Fibonacci fibo = new Fibonacci();
        
        System.out.println("Entre com o termo:");
        int termo = leia.nextInt();
        
        int resultado = fibo.calcular(termo);
        System.out.printf("Termo %d = %d\n", termo, resultado);
        
        leia.close();
    }
}


class Fibonacci {
    public int calcular(int n) {
        System.out.printf("fibo(%d)\n", n);
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Passo recursivo
        return calcular(n - 1) + calcular(n - 2);
    }
}
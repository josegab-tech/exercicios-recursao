import java.util.Arrays;
import java.util.LinkedList;

public class App {
    public static int pesquisa(LinkedList<Integer> lista, int alvo) {
        return lista.contains(alvo) ? 1 : 0;
    }

    public static boolean estaEmOrdemCrescente(LinkedList<Integer> lista) {
        if (lista == null || lista.isEmpty()) {
            return true;
        }
        int anterior = lista.getFirst();
        for (int atual : lista) {
            if (atual < anterior) {
                return false;
            }
            anterior = atual;
        }
        return true;
    }

    public static void removerPares(LinkedList<Integer> lista) {
        lista.removeIf(n -> n % 2 == 0);
    }

    public static int somaVetor(int[] vetor, int n) {
        if (n <= 0) {
            return 0;
        }
        return vetor[n - 1] + somaVetor(vetor, n - 1);
    }

    public static String decimalParaBinario(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";
        return decimalParaBinario(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        
        System.out.println("====== TESTANDO AS FUNÇÕES NATIVAS DO JAVA ======\n");

        LinkedList<Integer> minhaLista = new LinkedList<>();
        minhaLista.add(10);
        minhaLista.add(25);
        minhaLista.add(32);
        minhaLista.add(47);
        minhaLista.add(50); 

        System.out.println("Lista Inicial: " + minhaLista);

        System.out.println("\n[Teste 1] Pesquisa de elemento:");
        System.out.println("Pesquisando 25 (existe): " + pesquisa(minhaLista, 25)); 
        System.out.println("Pesquisando 99 (não existe): " + pesquisa(minhaLista, 99)); 

        System.out.println("\n[Teste 2] Verificação de Ordem Crescente:");
        System.out.println("A lista atual está ordenada? " + estaEmOrdemCrescente(minhaLista)); 
        
        LinkedList<Integer> listaBaguncada = new LinkedList<>(Arrays.asList(10, 5, 20));
        System.out.println("Lista bagunçada " + listaBaguncada + " está ordenada? " + estaEmOrdemCrescente(listaBaguncada));

        System.out.println("\n[Teste 3] Remoção de números pares:");
        System.out.println("Lista antes de remover pares: " + minhaLista);
        removerPares(minhaLista);
        System.out.println("Lista após remover pares (32 e 50 somem): " + minhaLista);

        System.out.println("\n[Teste 4] Soma Recursiva de Vetor:");
        int[] meuVetor = {2, 4, 6, 8, 10};
        System.out.println("Vetor: " + Arrays.toString(meuVetor));
        
        int totalSoma = somaVetor(meuVetor, meuVetor.length);
        System.out.println("Soma de todos os " + meuVetor.length + " elementos: " + totalSoma);

        System.out.println("\n[Teste 5] Conversão Decimal para Binário:");
        int numeroDecimal = 13;
        String resultadoBinario = decimalParaBinario(numeroDecimal);
        System.out.println("O número " + numeroDecimal + " em binário é: " + resultadoBinario);
        
        System.out.println("\n=================================================");
    }
}
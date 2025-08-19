import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Arrays;


public class BubbleSort {

    public static Integer[] carregarArquivo(String nomeArquivo) throws IOException {
        List<String> linhas = Files.readAllLines(Paths.get(nomeArquivo));
        Integer[] numeros = new Integer[linhas.size()];
        for (int i = 0; i < linhas.size(); i++) {
            numeros[i] = Integer.parseInt(linhas.get(i).trim());
        }
        return numeros;
    }

    public static void bubbleSortNaoOtimizado(Integer[] vetor) {
        int fase = 0;
        int compares = 0;
        int trades = 0;

        for (int i = 0; i < vetor.length - 1; i++) {
            fase++;
            for (int j = 0; j < vetor.length - 1; j++) {
                compares++;
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trades++;
                }
            }
        }

        System.out.println("Bubble Sort Não Otimizado:");
        System.out.println("Fases: " + fase);
        System.out.println("Comparações: " + compares);
        System.out.println("Trocas: " + trades);
    }

    public static void bubbleSortOtimizado(Integer[] vetor) {
        boolean troca;
        int fase = 0;
        int compares = 0;
        int trade = 0;

        do {
            troca = false;
            fase++;
            for (int i = 0; i < vetor.length - 1; i++) {
                compares++;
                if (vetor[i] > vetor[i + 1]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    troca = true;
                    trade++;
                }
            }
        } while (troca);

        System.out.println("Bubble Sort Otimizado:");
        System.out.println("Fases: " + fase);
        System.out.println("Comparações: " + compares);
        System.out.println("Trocas: " + trade);
    }

    public static void main(String[] args) throws IOException {
        Integer[] dados = carregarArquivo("numeros_aleatorios.txt");

        Integer[] copia1 = Arrays.copyOf(dados, dados.length);
        Integer[] copia2 = Arrays.copyOf(dados, dados.length);

        bubbleSortNaoOtimizado(copia1);
        bubbleSortOtimizado(copia2);
    }
}



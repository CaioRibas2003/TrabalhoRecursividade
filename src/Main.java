import java.util.Scanner;


public class Main {

    static int[] numeros;

    public static void main(String[] args) {

        ///Trabalho de Recursividade e Depuração
        ///Alunos: Caio Ribas, Guilherme Cansanção e Brian Paixão

        Scanner sc = new Scanner(System.in);

        int tamanho;

        do {

            System.out.println("Digite o tamanho do vetor:");
            tamanho = sc.nextInt();

            if (tamanho < 1) {
                System.out.println("Digite um número natural > 0");
                System.out.println();
            }

        } while (tamanho <= 0);

        numeros = new  int[tamanho];

        PreencherVetor(1);
        ExibirVetor(0);

    }

    public static int PreencherVetor(int valor) {

        if( valor == numeros.length){
            return numeros[valor-1] = valor;
        }

        numeros[valor-1] = valor;

        return PreencherVetor(valor + 1);
    }

    public static void ExibirVetor(int iteracao) {

        if (iteracao == numeros.length) {

            return;
        }

        System.out.println(numeros[iteracao]);

        ExibirVetor(iteracao + 1);
    }
}



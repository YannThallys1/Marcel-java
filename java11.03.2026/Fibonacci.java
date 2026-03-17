import java.util.Scanner;

/**
 * Utilitário para cálculo da sequência de Fibonacci.
 */
public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.println("Cálculo do n-ésimo termo da sequência de Fibonacci");

        // Loop de validação para garantir que a entrada seja um número inteiro positivo
        while (true) {
            System.out.print("Informe um número inteiro positivo (n): ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n > 0) {
                    break; // Sai do loop se a entrada for válida
                } else {
                    System.out.println("Erro: Por favor, informe um número POSITIVO (n > 0).");
                }
            } else {
                System.out.println("Erro: Entrada inválida. Informe um número INTEIRO.");
                scanner.next(); // Limpa o buffer do scanner
            }
        }

        long resultado = calcularFibonacci(n);
        System.out.println("F(" + n + ") = " + resultado);

        scanner.close();
    }

    /**
     * Calcula o n-ésimo termo da sequência de Fibonacci usando uma abordagem iterativa.
     * Esta abordagem é O(n) em tempo e O(1) em memória, sendo muito eficiente.
     * F(1) = 1, F(2) = 1, F(n) = F(n-1) + F(n-2)
     * 
     * @param n O termo que se deseja calcular
     * @return O valor do n-ésimo termo
     */
    public static long calcularFibonacci(int n) {
        // Casos base da sequência
        if (n == 1 || n == 2) {
            return 1;
        }

        long anterior = 1;      // F(n-2)
        long atual = 1;         // F(n-1)
        long proximo = 0;       // F(n)

        // Calcula progressivamente os termos até chegar em N
        for (int i = 3; i <= n; i++) {
            proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        return atual;
    }
}


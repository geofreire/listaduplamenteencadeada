public class Questao2 {
    
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("sequência de Fibonacci até ultrapassar 100:");
        int i = 0;
        int valor;
        do {
            valor = fibonacci(i);
            System.out.print(valor + " ");
            i++;
        } while (valor <= 100);
    }
}

import java.util.Stack;

public class Questao4 {

    public static boolean ehPalindromo(String texto) {
        Stack<Character> pilha = new Stack<>();
        String limpo = texto.replaceAll("\\s+", "").toLowerCase();

        for (char c : limpo.toCharArray())
            pilha.push(c);

        StringBuilder invertido = new StringBuilder();
        while (!pilha.isEmpty())
            invertido.append(pilha.pop());

        return limpo.equals(invertido.toString());
    }

    public static void main(String[] args) {
        String texto = "o ifba - paulo afonso completou 15 anos";
        System.out.println("Texto: " + texto);
        System.out.println("É palíndromo? " + (ehPalindromo(texto) ? "sim" : "não"));
    }
}

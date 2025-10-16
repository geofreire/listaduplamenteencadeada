public class Questao3 {

    public static int binarioParaDecimal(String binario, int indice) {
        if (indice == binario.length() - 1)
            return binario.charAt(indice) - '0';
        int bit = binario.charAt(indice) - '0';
        return (bit << (binario.length() - 1 - indice)) + binarioParaDecimal(binario, indice + 1);
    }

    public static void main(String[] args) {
        String binario = "0110010"; 
        int decimal = binarioParaDecimal(binario, 0);
        System.out.println("Binário: " + binario + " → Decimal: " + decimal);
    }
}

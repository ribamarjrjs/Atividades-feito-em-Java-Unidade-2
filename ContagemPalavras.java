// 8 - Contagem de Palavras com HashMap
      import java.util.HashMap;

class ContagemPalavras {
    public static void main(String[] args) {
        String frase = "o gato correu e o cachorro correu atrás do gato";
        String[] palavras = frase.split(" ");

        HashMap<String, Integer> contagem = new HashMap<>();

        for (String palavra : palavras) {
            contagem.put(palavra, contagem.getOrDefault(palavra, 0) + 1);
        }

        System.out.println("Contagem de palavras: " + contagem);
    }
}
// 5 - Inversão com Pilha
      import java.util.ArrayList;
      import java.util.Arrays;
      import java.util.Stack;

class InversaoComPilha {
    public static void main(String[] args) {
        ArrayList<String> produtos = new ArrayList<>(Arrays.asList("Mouse", "Teclado", "Monitor", "Cadeira"));
        Stack<String> pilha = new Stack<>();
        for (String p : produtos) pilha.push(p);

        ArrayList<String> invertida = new ArrayList<>();
        while (!pilha.isEmpty()) invertida.add(pilha.pop());

        System.out.println("Lista invertida com pilha: " + invertida);
    }
}
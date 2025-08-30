import java.util.*;

// 1 - Inversão de Lista
class InversaoLista {
    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<>();
        tarefas.add("Estudar");
        tarefas.add("Treinar");
        tarefas.add("Trabalhar");
        tarefas.add("Descansar");

        System.out.println("Lista original: " + tarefas);

        ArrayList<String> invertida = new ArrayList<>();
        for (int i = tarefas.size() - 1; i >= 0; i--) {
            invertida.add(tarefas.get(i));
        }

        System.out.println("Lista invertida: " + invertida);
    }
}
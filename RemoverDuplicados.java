// 2 - Remoção de Elementos Duplicados
     import java.util.ArrayList;
     import java.util.Arrays;
     
class RemoverDuplicados {
    public static void main(String[] args) {
        ArrayList<String> usuarios = new ArrayList<>(Arrays.asList(
            "Ana", "João", "Maria", "Ana", "Pedro", "Maria"
        ));

        ArrayList<String> unicos = new ArrayList<>();
        for (String u : usuarios) {
            if (!unicos.contains(u)) {
                unicos.add(u);
            }
        }

        System.out.println("Sem duplicados: " + unicos);
    }
}
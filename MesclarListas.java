// 3 - Mesclar Listas Intercaladas
     import java.util.ArrayList;
     import java.util.Arrays;

class MesclarListas {
    public static void main(String[] args) {
        ArrayList<String> lista1 = new ArrayList<>(Arrays.asList("Ana", "Carlos", "Pedro"));
        ArrayList<String> lista2 = new ArrayList<>(Arrays.asList("João", "Maria", "Fernanda"));

        ArrayList<String> mesclada = new ArrayList<>();
        int tamanho = Math.max(lista1.size(), lista2.size());

        for (int i = 0; i < tamanho; i++) {
            if (i < lista1.size()) mesclada.add(lista1.get(i));
            if (i < lista2.size()) mesclada.add(lista2.get(i));
        }

        System.out.println("Lista mesclada: " + mesclada);
    }
}

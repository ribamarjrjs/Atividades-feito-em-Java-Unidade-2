// 9 - Mesclar Mapas
      import java.util.HashMap;
      
class MesclarMapas {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque1 = new HashMap<>();
        estoque1.put("Mouse", 10);
        estoque1.put("Teclado", 5);

        HashMap<String, Integer> estoque2 = new HashMap<>();
        estoque2.put("Monitor", 7);
        estoque2.put("Teclado", 3);

        HashMap<String, Integer> estoqueFinal = new HashMap<>(estoque1);
        for (String chave : estoque2.keySet()) {
            estoqueFinal.put(chave, estoqueFinal.getOrDefault(chave, 0) + estoque2.get(chave));
        }

        System.out.println("Estoque final: " + estoqueFinal);
    }
}


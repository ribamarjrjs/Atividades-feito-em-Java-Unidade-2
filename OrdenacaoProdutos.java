// 10 - Ordenação (Bubble Sort Decrescente)
      import java.util.Arrays;

class OrdenacaoProdutos {
    public static void main(String[] args) {
        int[] vendas = {50, 120, 30, 200, 90};

        for (int i = 0; i < vendas.length - 1; i++) {
            for (int j = 0; j < vendas.length - 1 - i; j++) {
                if (vendas[j] < vendas[j + 1]) {
                    int temp = vendas[j];
                    vendas[j] = vendas[j + 1];
                    vendas[j + 1] = temp;
                }
            }
        }

        System.out.println("Vendas ordenadas decrescente: " + Arrays.toString(vendas));
    }
}
// 4 - Verificação de Expressões com Pilha
      import java.util.Stack;

class VerificacaoExpressoes {
    public static void main(String[] args) {
        String expressao = "(2 + (3 * (4 - 1)))";
        Stack<Character> pilha = new Stack<>();
        boolean balanceada = true;

        for (char c : expressao.toCharArray()) {
            if (c == '(') pilha.push(c);
            else if (c == ')') {
                if (pilha.isEmpty()) {
                    balanceada = false;
                    break;
                }
                pilha.pop();
            }
        }

        if (!pilha.isEmpty()) balanceada = false;

        System.out.println("Expressão balanceada? " + balanceada);
    }
}

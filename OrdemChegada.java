// 7 - Ordem de Chegada
      import java.util.LinkedList;
      import java.util.Queue;

class OrdemChegada {
    public static void main(String[] args) {
        Queue<String> clientes = new LinkedList<>();
        clientes.add("Cliente A");
        clientes.add("Cliente B");
        clientes.add("Cliente C");

        System.out.println("Ordem de chegada:");
        while (!clientes.isEmpty()) {
            System.out.println("Atendido: " + clientes.poll());
        }
    }
}
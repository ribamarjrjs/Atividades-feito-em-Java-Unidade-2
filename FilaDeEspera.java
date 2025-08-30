// 6 - Sistema de Fila de Espera
      import java.util.LinkedList;
      import java.util.Queue;

class FilaDeEspera {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        fila.add("Paciente 1");
        fila.add("Paciente 2");
        fila.add("Paciente 3");

        System.out.println("Fila inicial: " + fila);

        System.out.println("Atendido: " + fila.poll());
        System.out.println("Fila atual: " + fila);
    }
}

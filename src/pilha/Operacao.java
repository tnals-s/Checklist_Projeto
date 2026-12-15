
package pilha;

public class Operacao {

    // Estados possíveis das tarefas
    public static final int PENDENTE = 0;
    public static final int EM_ANDAMENTO = 1;
    public static final int CONCLUIDA = 2;
    public static final int CANCELADA = 3;

    // Dados da operação
    private int codigoTarefa;
    private int estadoAnterior;

    // Construtor
    public Operacao(int codigoTarefa, int estadoAnterior) {
        this.codigoTarefa = codigoTarefa;
        this.estadoAnterior = estadoAnterior;
    }

    // Retorna o código da tarefa
    public int getCodigoTarefa() {
        return codigoTarefa;
    }

    // Retorna o estado anterior
    public int getEstadoAnterior() {
        return estadoAnterior;
    }
}

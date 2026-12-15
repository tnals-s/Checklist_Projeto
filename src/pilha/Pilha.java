
package pilha;

public class Pilha {

    private static final int MAX = 100;

    private Operacao[] itens;
    private int topo;

    // Construtor
    public Pilha() {
        itens = new Operacao[MAX];
        topo = -1;
    }

    // Verifica se está vazia
    public boolean estaVazia() {
        return topo == -1;
    }

    // Verifica se está cheia
    public boolean estaCheia() {
        return topo == MAX - 1;
    }

    // Insere uma operação
    public boolean push(Operacao operacao) {

        if (operacao == null || estaCheia()) {
            return false;
        }

        topo++;
        itens[topo] = operacao;

        return true;
    }

    // Remove a última operação
    public Operacao pop() {

        if (estaVazia()) {
            return null;
        }

        Operacao operacao = itens[topo];
        itens[topo] = null;
        topo--;

        return operacao;
    }

    // Consulta o topo
    public Operacao consultarTopo() {

        if (estaVazia()) {
            return null;
        }

        return itens[topo];
    }

    // Retorna a quantidade
    public int tamanho() {
        return topo + 1;
    }

    // Consulta uma operação sem removê-la
    public Operacao consultar(int indice) {

        if (indice < 0 || indice > topo) {
            return null;
        }

        return itens[indice];
    }
}
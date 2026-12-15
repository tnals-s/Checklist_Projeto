
package modelo;

public class Tarefa {

    private int codigoTarefa;
    private String descricao;
    private int estado;

    // Construtor
    public Tarefa(int codigoTarefa, String descricao) {
        this.codigoTarefa = codigoTarefa;
        this.descricao = descricao;
        this.estado = 0;
    }

    public int getCodigoTarefa() {
        return codigoTarefa;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        if (estado < 0 || estado > 3) {
            throw new IllegalArgumentException(
                "Estado inválido! Utilize valores de 0 a 3."
            );
        }

        this.estado = estado;
    }
}

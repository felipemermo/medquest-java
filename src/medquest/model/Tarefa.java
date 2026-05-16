package medquest.model;

public class Tarefa {
    private int idTarefa;
    private String titulo;
    private String descricao;
    private Usuario responsavel;
    private String status;
    private int pontos;

    public Tarefa(int idTarefa, String titulo, String descricao, Usuario responsavel, int pontos) {
        this.idTarefa = idTarefa;
        this.titulo = titulo;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.status = "Pendente";
        this.pontos = pontos;
    }

    public int getIdTarefa() {
        return idTarefa;
    }

    public String getTitulo() {
        return titulo;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public String getStatus() {
        return status;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean isConcluida() {
        return status.equalsIgnoreCase("Concluída");
    }

    public void concluir() {
        if (!isConcluida()) {
            this.status = "Concluída";
            responsavel.adicionarPontos(pontos);
        }
    }

    @Override
    public String toString() {
        return idTarefa + " - " + titulo + " | Responsável: " + responsavel.getNome() + " | Status: " + status + " | Pontos: " + pontos;
    }
}

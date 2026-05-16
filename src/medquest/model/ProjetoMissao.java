package medquest.model;

import java.util.ArrayList;
import java.util.List;

public class ProjetoMissao {
    private int idProjeto;
    private String nome;
    private String descricao;
    private String status;
    private List<Tarefa> tarefas;

    public ProjetoMissao(int idProjeto, String nome, String descricao) {
        this.idProjeto = idProjeto;
        this.nome = nome;
        this.descricao = descricao;
        this.status = "Planejado";
        this.tarefas = new ArrayList<>();
    }

    public int getIdProjeto() {
        return idProjeto;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatus() {
        return status;
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        status = "Em andamento";
    }

    public double calcularProgresso() {
        if (tarefas.isEmpty()) {
            return 0;
        }

        int concluidas = 0;
        for (Tarefa tarefa : tarefas) {
            if (tarefa.isConcluida()) {
                concluidas++;
            }
        }

        return (concluidas * 100.0) / tarefas.size();
    }

    @Override
    public String toString() {
        return idProjeto + " - " + nome + " | Status: " + status + " | Progresso: " + String.format("%.1f", calcularProgresso()) + "%";
    }
}

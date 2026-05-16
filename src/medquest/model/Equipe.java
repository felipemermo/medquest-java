package medquest.model;

import java.util.ArrayList;
import java.util.List;

public class Equipe {
    private int idEquipe;
    private String nome;
    private String descricao;
    private List<Usuario> membros;

    public Equipe(int idEquipe, String nome, String descricao) {
        this.idEquipe = idEquipe;
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
    }

    public void adicionarMembro(Usuario usuario) {
        membros.add(usuario);
    }

    public List<Usuario> getMembros() {
        return membros;
    }

    @Override
    public String toString() {
        return idEquipe + " - " + nome + " | Membros: " + membros.size();
    }
}

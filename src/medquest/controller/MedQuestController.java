package medquest.controller;

import medquest.model.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MedQuestController {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<ProjetoMissao> projetos = new ArrayList<>();

    private int proximoIdUsuario = 1;
    private int proximoIdProjeto = 1;
    private int proximoIdTarefa = 1;

    public Usuario cadastrarUsuario(String nome, String email, String perfil) {
        Usuario usuario;

        if (perfil.equalsIgnoreCase("Professor")) {
            usuario = new Professor(proximoIdUsuario++, nome, email, "Saúde");
        } else if (perfil.equalsIgnoreCase("Administrador")) {
            usuario = new Administrador(proximoIdUsuario++, nome, email);
        } else {
            usuario = new Aluno(proximoIdUsuario++, nome, email, "0000");
        }

        usuarios.add(usuario);
        return usuario;
    }

    public ProjetoMissao cadastrarProjeto(String nome, String descricao) {
        ProjetoMissao projeto = new ProjetoMissao(proximoIdProjeto++, nome, descricao);
        projetos.add(projeto);
        return projeto;
    }

    public Tarefa cadastrarTarefa(int idProjeto, int idUsuario, String titulo, String descricao, int pontos) {
        ProjetoMissao projeto = buscarProjetoPorId(idProjeto);
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (projeto == null || usuario == null) {
            throw new IllegalArgumentException("Projeto ou usuário não encontrado.");
        }

        Tarefa tarefa = new Tarefa(proximoIdTarefa++, titulo, descricao, usuario, pontos);
        projeto.adicionarTarefa(tarefa);
        return tarefa;
    }

    public void concluirTarefa(int idTarefa) {
        for (ProjetoMissao projeto : projetos) {
            for (Tarefa tarefa : projeto.getTarefas()) {
                if (tarefa.getIdTarefa() == idTarefa) {
                    tarefa.concluir();
                    return;
                }
            }
        }

        throw new IllegalArgumentException("Tarefa não encontrada.");
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdUsuario() == id) {
                return usuario;
            }
        }
        return null;
    }

    public ProjetoMissao buscarProjetoPorId(int id) {
        for (ProjetoMissao projeto : projetos) {
            if (projeto.getIdProjeto() == id) {
                return projeto;
            }
        }
        return null;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<ProjetoMissao> getProjetos() {
        return projetos;
    }

    public List<Usuario> getRanking() {
        List<Usuario> ranking = new ArrayList<>(usuarios);
        ranking.sort(Comparator.comparingInt(Usuario::getPontuacaoTotal).reversed());
        return ranking;
    }

    public String gerarRelatorio() {
        StringBuilder sb = new StringBuilder();
        sb.append("RELATÓRIO MEDQUEST\n\n");

        sb.append("Usuários cadastrados: ").append(usuarios.size()).append("\n");
        sb.append("Projetos cadastrados: ").append(projetos.size()).append("\n\n");

        sb.append("Projetos e progresso:\n");
        for (ProjetoMissao projeto : projetos) {
            sb.append("- ").append(projeto).append("\n");
        }

        sb.append("\nRanking de pontuação:\n");
        for (Usuario usuario : getRanking()) {
            sb.append("- ").append(usuario.getNome())
              .append(": ").append(usuario.getPontuacaoTotal())
              .append(" pontos\n");
        }

        return sb.toString();
    }
}

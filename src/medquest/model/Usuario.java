package medquest.model;

public class Usuario {
    private int idUsuario;
    private String nome;
    private String email;
    private String perfil;
    private int pontuacaoTotal;

    public Usuario(int idUsuario, String nome, String email, String perfil) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
        this.pontuacaoTotal = 0;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPerfil() {
        return perfil;
    }

    public int getPontuacaoTotal() {
        return pontuacaoTotal;
    }

    public void adicionarPontos(int pontos) {
        this.pontuacaoTotal += pontos;
    }

    @Override
    public String toString() {
        return idUsuario + " - " + nome + " (" + perfil + ") | Pontos: " + pontuacaoTotal;
    }
}

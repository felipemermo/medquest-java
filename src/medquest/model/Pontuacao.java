package medquest.model;

public class Pontuacao {
    private Usuario usuario;
    private int pontos;

    public Pontuacao(Usuario usuario, int pontos) {
        this.usuario = usuario;
        this.pontos = pontos;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public int getPontos() {
        return pontos;
    }
}

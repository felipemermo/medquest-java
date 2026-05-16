package medquest.model;

public class Aluno extends Usuario {
    private String matricula;

    public Aluno(int idUsuario, String nome, String email, String matricula) {
        super(idUsuario, nome, email, "Aluno");
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }
}

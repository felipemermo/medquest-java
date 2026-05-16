package medquest.model;

public class Professor extends Usuario {
    private String disciplina;

    public Professor(int idUsuario, String nome, String email, String disciplina) {
        super(idUsuario, nome, email, "Professor");
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }
}

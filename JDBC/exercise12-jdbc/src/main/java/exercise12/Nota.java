package exercise12;

/**
 *
 * @author andrelauterjung
 */
public class Nota {

    private String disciplina;
    private int nota;

    public Nota(String disciplina, int nota) {
        setDisciplina(disciplina);
        setNota(nota);

    }

    public String getDisciplina() {
        return disciplina;
    }

    private void setDisciplina(String disciplina) {
        if (disciplina == null || disciplina.isBlank()) {
            throw new IllegalArgumentException("O nome da disciplina não pode ser nulo ou vazio.");
        }
        this.disciplina = disciplina;
    }

    public int getNota() {
        return nota;
    }

    private void setNota(int nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        this.nota = nota;
    }

}

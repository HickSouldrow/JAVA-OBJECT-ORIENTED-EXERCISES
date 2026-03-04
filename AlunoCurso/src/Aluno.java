public class Aluno {
    private String nome;
    private Curso curso;

    public Aluno(String nome, Curso curso) {
        this.nome = nome;
        this.curso = curso;
    }

    public void setCurso(Curso novoCurso) {
        this.curso = novoCurso;
        System.out.println("O aluno " + this.nome + " agora está no curso de " + novoCurso.getNome());
    }

    public void exibirRelatorio() {
        System.out.println("Aluno: " + this.nome);
        if (this.curso != null) {
            System.out.println("Curso Associado: " + this.curso.getNome());
        } else {
            System.out.println("Aluno não matriculado em nenhum curso.");
        }
    }
}
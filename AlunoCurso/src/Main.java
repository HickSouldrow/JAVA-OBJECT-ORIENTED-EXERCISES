public class Main {
    public static void main(String[] args) {
        Curso ads = new Curso("Análise e Desenvolvimento de Sistemas");
        Curso engenharia = new Curso("Engenharia de Software");

        Aluno aluno1 = new Aluno("Henrique da Silva", ads);

        System.out.println("--- Dados Iniciais ---");
        aluno1.exibirRelatorio();

        System.out.println("----------------------");

        aluno1.setCurso(engenharia);
        aluno1.exibirRelatorio();
    }
}
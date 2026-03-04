public class Main {
    public static void main(String[] args) {

        Funcionario f1 = new Funcionario("Raul Souza Sá");
        Funcionario f2 = new Funcionario("Matheus Silva");
        Funcionario f3 = new Funcionario("Pedro Lima");

        Departamento deptoTI = new Departamento("Tecnologia da Informação");

        deptoTI.adicionarFuncionario(f1);
        deptoTI.adicionarFuncionario(f2);
        deptoTI.adicionarFuncionario(f3);

        deptoTI.listarFuncionarios();
        
        deptoTI.removerFuncionario(f2);
        deptoTI.listarFuncionarios();
    }
}
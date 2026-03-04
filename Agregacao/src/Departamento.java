import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String nome;
    private List<Funcionario> funcionarios; // Agregação

    public Departamento(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(Funcionario f) {
        this.funcionarios.add(f);
    }

    public void removerFuncionario(Funcionario f) {
        if (this.funcionarios.contains(f)) {
            this.funcionarios.remove(f);
            System.out.println("Funcionário " + f.getNome() + " removido do departamento " + this.nome);
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    public void listarFuncionarios() {
        System.out.println("--- Funcionários do Depto: " + this.nome + " ---");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário alocado.");
        } else {
            for (Funcionario f : funcionarios) {
                System.out.println("- " + f.getNome());
            }
        }
    }
}
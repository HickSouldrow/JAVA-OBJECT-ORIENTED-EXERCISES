public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void envelhecer(int anos) {
        if (anos > 0) {
            this.idade += anos;
        } else {
            System.out.println("Erro: A quantidade de anos deve ser positiva.");
        }
    }
}
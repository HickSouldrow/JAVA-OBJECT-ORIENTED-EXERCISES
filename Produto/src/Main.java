public class Main {
    public static void main(String[] args) {

        Produto p1 = new Produto("Notebook Gamer", 4500.00, 10);

        Produto p2 = new Produto();
        p2.setNome("Mouse Sem Fio");
        p2.setPreco(120.50);
        p2.setQuantidade(50);


        System.out.println("--- Testando Validações ---");
        p2.setPreco(-50.00);
        p2.setQuantidade(-5);
        System.out.println();

        p1.exibirInformacoes();
        System.out.println();
        p2.exibirInformacoes();

        System.out.println("\nConsultando apenas o nome do primeiro produto: " + p1.getNome());
    }
}
public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Arthut Morgan", 25);

        System.out.println("Antes:");
        System.out.println("Nome: " + p1.getNome());
        System.out.println("Idade: " + p1.getIdade());

        p1.envelhecer(5);

        System.out.println("\nDepois:");
        System.out.println("Nome: " + p1.getNome());
        System.out.println("Idade: " + p1.getIdade());
    }
}
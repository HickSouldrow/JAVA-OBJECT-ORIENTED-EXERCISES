public class Main {
    public static void main(String[] args) {
        Veiculo[] frota = new Veiculo[3];

        frota[0] = new Carro("Toyota", "Corolla", 2022, 4);
        frota[1] = new Moto("Honda", "CB 500", 2021, "Esportivo");
        frota[2] = new Carro("Fiat", "Uno", 2015, 2);

        System.out.println("Relatório da Locadora");
        for (Veiculo v : frota) {
            v.exibirDados();
            System.out.println(" ");
        }
    }
}
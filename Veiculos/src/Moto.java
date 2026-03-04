public class Moto extends Veiculo {
    private String tipoGuidao;

    public Moto(String marca, String modelo, int ano, String tipoGuidao) {
        super(marca, modelo, ano);
        this.tipoGuidao = tipoGuidao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Tipo: Moto | Guidão: " + tipoGuidao);
    }
}
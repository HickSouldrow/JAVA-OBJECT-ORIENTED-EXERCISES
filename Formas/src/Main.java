import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Criando um array de formas (Polimorfismo)
        Forma[] formas = new Forma[2];
        formas[0] = new Circulo(5.0);
        formas[1] = new Retangulo(10.0, 4.0);

        StringBuilder relatorio = new StringBuilder("--- Áreas e Perímetros ---\n\n");

        for (Forma f : formas) {
            String tipo = f.getClass().getSimpleName();
            relatorio.append("Tipo: ").append(tipo).append("\n");
            relatorio.append(String.format("Área: %.2f\n", f.calcularArea()));
            relatorio.append(String.format("Perímetro: %.2f\n", f.calcularPerimetro()));
            relatorio.append("\n");
        }

        JOptionPane.showMessageDialog(null, relatorio.toString(), "Relatório de Formas", JOptionPane.INFORMATION_MESSAGE);
    }
}
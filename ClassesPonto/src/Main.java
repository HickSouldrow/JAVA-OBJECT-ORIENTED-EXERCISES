public class Main {
    public static void main(String[] args) {

        Ponto p1 = new Ponto(1, 2);
        Ponto p2 = new Ponto(4, 6);
        Ponto p3 = new Ponto(7, 10);

        System.out.println("--- Teste da Classe Ponto ---");
        System.out.println("Ponto 1: (" + p1.getX() + ", " + p1.getY() + ")");
        System.out.println("Ponto 2: (" + p2.getX() + ", " + p2.getY() + ")");

        double dist = p1.calcularDistancia(p2);
        System.out.printf("Distância entre P1 e P2: %.2f\n", dist);

        double m = p1.calcularCoeficienteAngular(p2);
        if (Double.isNaN(m)) {
            System.out.println("Coeficiente Angular: Indefinido (Reta Vertical)");
        } else {
            System.out.printf("Coeficiente Angular (m): %.2f\n", m);
        }

        System.out.println("\nVerificação de Colinearidade:");
        boolean ehColinear = Ponto.saoColineares(p1, p2, p3);
        System.out.println("P1, P2 e P3 (7,10) são colineares? " + (ehColinear ? "Sim" : "Não"));

        Ponto p4 = new Ponto(5, 5);
        System.out.println("P1, P2 e P4 (5,5) são colineares? " +
                (Ponto.saoColineares(p1, p2, p4) ? "Sim" : "Não"));
    }
}
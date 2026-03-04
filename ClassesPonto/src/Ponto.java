public class Ponto {
    private double x;
    private double y;

    public Ponto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public double calcularDistancia(Ponto p2) {
        return Math.sqrt(Math.pow(p2.x - this.x, 2) + Math.pow(p2.y - this.y, 2));
    }

    public double calcularCoeficienteAngular(Ponto p2) {
        if (p2.x == this.x) {
            return Double.NaN;
        }
        return (p2.y - this.y) / (p2.x - this.x);
    }

    public static boolean saoColineares(Ponto p1, Ponto p2, Ponto p3) {
        double determinante = p1.x * (p2.y - p3.y) +
                p2.x * (p3.y - p1.y) +
                p3.x * (p1.y - p2.y);
        return determinante == 0;
    }
}
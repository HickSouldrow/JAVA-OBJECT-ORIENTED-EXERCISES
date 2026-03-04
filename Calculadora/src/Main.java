import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        // 1. Pergunta qual operação o usuário deseja
        String[] opcoes = {"Somar", "Subtrair", "Multiplicar"};
        int escolha = JOptionPane.showOptionDialog(null,
                "O que você deseja fazer?",
                "Calculadora POO",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, opcoes, opcoes[0]);

        String num1Str = JOptionPane.showInputDialog("Digite o primeiro número:");
        String num2Str = JOptionPane.showInputDialog("Digite o segundo número:");

        try {
            double n1 = Double.parseDouble(num1Str);
            double n2 = Double.parseDouble(num2Str);
            double resultado = 0;
            String operacao = "";

            switch (escolha) {
                case 0:
                    resultado = calc.somar(n1, n2);
                    operacao = "Soma";
                    break;
                case 1:
                    resultado = calc.subtrair(n1, n2);
                    operacao = "Subtração";
                    break;
                case 2:
                    resultado = calc.multiplicar(n1, n2);
                    operacao = "Multiplicação";
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Operação cancelada.");
                    return;
            }

            JOptionPane.showMessageDialog(null,
                    "O resultado da " + operacao + " é: " + resultado,
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Por favor, digite apenas números válidos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}
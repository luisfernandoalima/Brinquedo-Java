import java.nio.file.*;

import javax.swing.*;

public class App {
        public static void main(String[] args) throws Exception {
                System.out.println("Brinquedo!");

                String caminho = "src/bateria.txt";

                String txtBateria = new String(Files.readAllBytes(Paths.get(caminho))).trim();
                int valorBateria = Integer.parseInt(txtBateria);

                Calculadora calculadora = new Calculadora(new Robo(valorBateria));
                boolean loop = true;
                do {
                        double num1, num2;
                        int operacao;
                        String entrada;

                        JOptionPane.showMessageDialog(null,
                                        "Oi, eu sou o " + calculadora.getRobo().getNome() + " e estou com "
                                                        + calculadora.getRobo().getBateria()
                                                        + " de bateria.\nVamos calcular!",
                                        "Robô",
                                        JOptionPane.PLAIN_MESSAGE);

                        entrada = JOptionPane.showInputDialog(null, "Digite um número:");
                        num1 = Double.parseDouble(entrada);

                        entrada = JOptionPane.showInputDialog(null, "Digite outro número");
                        num2 = Double.parseDouble(entrada);

                        entrada = JOptionPane.showInputDialog(null,
                                        "Escolha a operação:\n1-Adição;\n2-Subtração\n3-Multiplicação;\n4-Divisão.");
                        operacao = Integer.parseInt(entrada);

                        switch (operacao) {
                                case 1:
                                        JOptionPane.showMessageDialog(null,
                                                        "A soma será: " + calculadora.Soma(num1, num2),
                                                        "Calculadora",
                                                        JOptionPane.PLAIN_MESSAGE);

                                        calculadora.getRobo().setBateria(calculadora.getRobo().getBateria() - 1);

                                        Files.write(Paths.get(caminho),
                                                        String.valueOf(calculadora.getRobo().getBateria()).getBytes());
                                        break;
                                case 2:
                                        JOptionPane.showMessageDialog(null,
                                                        "A subtração será: " + calculadora.Subtacao(num1, num2),
                                                        "Calculadora",
                                                        JOptionPane.PLAIN_MESSAGE);

                                        calculadora.getRobo().setBateria(calculadora.getRobo().getBateria() - 1);

                                        Files.write(Paths.get(caminho),
                                                        String.valueOf(calculadora.getRobo().getBateria()).getBytes());
                                        break;
                                case 3:
                                        JOptionPane.showMessageDialog(null,
                                                        "A multiplicação será: "
                                                                        + calculadora.Multiplicacao(num1, num2),
                                                        "Calculadora",
                                                        JOptionPane.PLAIN_MESSAGE);

                                        calculadora.getRobo().setBateria(calculadora.getRobo().getBateria() - 1);

                                        Files.write(Paths.get(caminho),
                                                        String.valueOf(calculadora.getRobo().getBateria()).getBytes());
                                        break;
                                case 4:
                                        JOptionPane.showMessageDialog(null,
                                                        "A divisão será: " + calculadora.Divisao(num1, num2),
                                                        "Calculadora",
                                                        JOptionPane.PLAIN_MESSAGE);

                                        calculadora.getRobo().setBateria(calculadora.getRobo().getBateria() - 1);

                                        Files.write(Paths.get(caminho),
                                                        String.valueOf(calculadora.getRobo().getBateria()).getBytes());
                                        break;
                                default:
                                        JOptionPane.showMessageDialog(null, "Opção inválida!", "Calculadora",
                                                        JOptionPane.PLAIN_MESSAGE);
                                        break;
                        }

                        JOptionPane.showMessageDialog(null,
                                        "Agora estou com " + calculadora.getRobo().getBateria() + " de bateria.",
                                        "Robô", JOptionPane.PLAIN_MESSAGE);

                        int reeiniciar = JOptionPane.showConfirmDialog(null, "Deseja continuar?", "Confirmação",
                                        JOptionPane.YES_NO_OPTION);
                        loop = (reeiniciar == JOptionPane.YES_OPTION);
                } while (loop);

        }
}

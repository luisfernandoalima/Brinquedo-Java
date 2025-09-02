public class Calculadora {
    Robo robo;

    public Calculadora(Robo robo){
        this.robo = robo;
    }

    public double Soma(double numero1, double numero2) {
        return numero1 + numero2;
    }

    public double Subtacao(double numero1, double numero2) {
        return numero1 - numero2;
    }

    public double Multiplicacao(double numero1, double numero2) {
        return numero1 * numero2;
    }

    public double Divisao(double numero1, double numero2) {
        return numero1 / numero2;
    }

    public Robo getRobo() {
        return this.robo;
    }

    public void setRobo(Robo robo) {
        this.robo = robo;
    }
}

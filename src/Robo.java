public class Robo {
    private String nome;
    private String data_fab;
    private int bateria;

    public Robo(int bateria) {
        this.nome = "BumbleBee";
        this.data_fab = "26-08-2025";
        this.bateria = bateria;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData_fab() {
        return this.data_fab;
    }

    public void setData_fab(String data_fab) {
        this.data_fab = data_fab;
    }

    public int getBateria() {
        return this.bateria;
    }

    public void setBateria(int bateria) {
        this.bateria = bateria;
    }
}

public class AnalisadorRisco {
    private ModeloRisco modelo;

    public AnalisadorRisco(ModeloRisco modelo) {
        this.modelo = modelo;
    }

    public void setModelo(ModeloRisco modelo) {
        this.modelo = modelo;
    }

    public double analisar(double renda, double patrimonio, double idade) {
        return modelo.calcular(renda, patrimonio, idade);
    }
}

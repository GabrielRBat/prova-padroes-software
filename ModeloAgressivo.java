public class ModeloAgressivo implements ModeloRisco {
    @Override
    public double calcular(double renda, double patrimonio, double idade) {
        return (renda * 0.7) + (patrimonio * 0.2) - (idade * 0.1);
    }
}

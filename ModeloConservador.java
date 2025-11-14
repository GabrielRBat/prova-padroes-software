public class ModeloConservador implements ModeloRisco {
    @Override
    public double calcular(double renda, double patrimonio, double idade) {
        return (renda * 0.2) + (patrimonio * 0.6) - (idade * 0.2);
    }
}

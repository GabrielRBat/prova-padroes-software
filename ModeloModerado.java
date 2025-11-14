public class ModeloModerado implements ModeloRisco {
    @Override
    public double calcular(double renda, double patrimonio, double idade) {
        return (renda * 0.4) + (patrimonio * 0.4) - (idade * 0.2);
    }
}

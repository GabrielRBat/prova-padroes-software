public class RelatorioDiario implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando relatório diário com dados do dia atual.");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório diário em formato PDF.");
    }
}

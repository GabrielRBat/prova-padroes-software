public class RelatorioSemanal implements Relatorio {

    @Override
    public void preparar() {
        System.out.println("Preparando relatório semanal com métricas acumuladas.");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando relatório semanal em formato Excel.");
    }
}

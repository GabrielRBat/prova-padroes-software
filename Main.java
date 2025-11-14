public class Main {
    public static void main(String[] args) {

        RelatorioFactory diario = new RelatorioDiarioFactory();
        diario.processarRelatorio();

        System.out.println();

        RelatorioFactory semanal = new RelatorioSemanalFactory();
        semanal.processarRelatorio();
    }
}

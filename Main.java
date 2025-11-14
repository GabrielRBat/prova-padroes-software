public class Main {
    public static void main(String[] args) {

        AnalisadorRisco analisador = new AnalisadorRisco(new ModeloAgressivo());
        System.out.println(analisador.analisar(5000, 20000, 30));

        analisador.setModelo(new ModeloModerado());
        System.out.println(analisador.analisar(5000, 20000, 30));

        analisador.setModelo(new ModeloConservador());
        System.out.println(analisador.analisar(5000, 20000, 30));
    }
}

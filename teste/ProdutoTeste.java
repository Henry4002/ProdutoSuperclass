package teste;

import modelo.Filme;
import modelo.Serie;

public class ProdutoTeste {
    public static void main(String[] args) {

        Serie serie1 = new Serie("Breaking Bad", 2013, "Ação",140,104, 20, 7);
        Filme filme1 = new Filme("O Resgate do Soldado Ryan", 1995,"Guerra",150,108);

        serie1.infoObra();
        filme1.infoObra();
        serie1.aplicarDesconto(20);
        filme1.aplicarDesconto(40);
        serie1.infoObra();
        filme1.infoObra();

    }
}

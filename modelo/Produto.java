package modelo;

public class Produto {
    private String nome;
    private int anoLancamento;
    private String genero;
    private double preco;
    public Produto(String nome, int anoLancamento, String genero, double preco) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public double getPreco() {
        return preco;
    }

    public void infoObra(){
        String info = """
                Nome: %s
                Ano Lançamento: %d
                Gênero: %s
                Preço: %.2f""".formatted(nome,anoLancamento,genero,preco);
        System.out.println(info);
    }
    public double aplicarDesconto(double desconto){
        if (desconto <= 0) {
            System.out.println("Coloque um valor acima de zero.");
        } else {
            double valorDesconto = preco * (desconto/100);
            preco -= valorDesconto;
        }
        return preco;
    }
}

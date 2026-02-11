package modelo;

public class Filme extends Produto{
    private int duracaoMinutos;

    public Filme(String nome, int anoLancamento, String genero, int duracaoMinutos, double preco){
        super(nome, anoLancamento, genero,preco);
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getDuracaoMinutos(){
        return  duracaoMinutos;
    }
    @Override
    public void infoObra(){
        super.infoObra();
        System.out.println("Duração: "+ duracaoMinutos+"\n");
    }
}

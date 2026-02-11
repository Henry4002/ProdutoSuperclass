package modelo;

public class Serie extends Produto {
    private int numeroEpisodios;
    private int epPorTemporada;
    private int numTemporada;
    public Serie(String nome, int anoLancamento, String genero, int numeroEpisodios, double preco, int epPorTemporada,int numTemporada) {
        super(nome, anoLancamento, genero,preco);
        this.numeroEpisodios = numeroEpisodios;
        this.epPorTemporada = epPorTemporada;
        this.numTemporada = numTemporada;
    }
    public int getEpPorTemporada(){
        return epPorTemporada;
    }
    public int getNumTemporada(){
        return numTemporada;
    }

    public int getNumeroEpisodios(){
        return numeroEpisodios;
    }

    @Override
    public void infoObra() {
        super.infoObra();
        System.out.println("Número de Episódios: " + numeroEpisodios+"\nNúmeros de Temporadas: "+ numTemporada+"\nNúmeros de ep por Temporada: "+epPorTemporada+"\n");
    }
}

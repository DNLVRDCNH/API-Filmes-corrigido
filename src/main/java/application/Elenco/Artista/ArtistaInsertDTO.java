package application.Elenco.Artista;

public record ArtistaInsertDTO(String nome) {
    public ArtistaInsertDTO(Artista dados){
        this(dados.getNome());
    }
}

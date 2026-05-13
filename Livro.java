public class Livro {

    private int    id;
    private String titulo;
    private String autor;
    private String genero;
    private int    anoPublicacao;

    public Livro(int id, String titulo, String autor, String genero, int anoPublicacao) {
        this.id            = id;
        this.titulo        = titulo;
        this.autor         = autor;
        this.genero        = genero;
        this.anoPublicacao = anoPublicacao;
    }

    public int    getId()            { return id; }
    public String getTitulo()        { return titulo; }
    public String getAutor()         { return autor; }
    public String getGenero()        { return genero; }
    public int    getAnoPublicacao() { return anoPublicacao; }

    public void setTitulo(String titulo)            { this.titulo        = titulo; }
    public void setAutor(String autor)              { this.autor         = autor; }
    public void setGenero(String genero)            { this.genero        = genero; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    @Override
    public String toString() {
        return String.format(
            "  ID:     %d%n  Titulo: %s%n  Autor:  %s%n  Genero: %s%n  Ano:    %d",
            id, titulo, autor, genero, anoPublicacao
        );
    }
}

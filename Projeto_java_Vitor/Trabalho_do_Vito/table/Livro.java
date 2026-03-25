package table;
import java.util.List;
import table.Exemplar;

public class Livro {
    private String isbn;
    private String titulo;
    private String autores;
    private String categorias;
    private String ano;
    private String palavraChave;
    private List<Exemplar> exemplares;

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutores() {
        return autores;
    }
    public void setAutores(String autores) {
        this.autores = autores;
    }
    public String getCategorias() {
        return categorias;
    }
    public void setCategorias(String categorias) {
        this.categorias = categorias;
    }
    public String getAno() {
        return ano;
    }
    public void setAno(String ano) {
        this.ano = ano;
    }
    public String getPalavraChave() {
        return palavraChave;
    }
    public void setPalavraChave(String palavraChave) {
        this.palavraChave = palavraChave;
    }

    public Livro(String isbn, String titulo, String autores, String categorias, String ano, String palavraChave) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autores = autores;
        this.categorias = categorias;
        this.ano = ano;
        this.palavraChave = palavraChave;
    }  

    public List<Exemplar> getExemplares() {
        return exemplares;
    }

    public void mostrarExemplares(Exemplar exemplar){
        for(Exemplar ex : exemplares){
            System.out.println("ID: " + ex.getId() + " | ISBN: " + ex.getIsbn() + " | Status: " + ex.getStatus());
        }
    }

}

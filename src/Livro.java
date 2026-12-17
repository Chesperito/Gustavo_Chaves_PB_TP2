import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private List<Exemplar> exemplares = new ArrayList<>();

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public void adicionarExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
    }

    public List<Exemplar> getExemplares() {

        return exemplares;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
}
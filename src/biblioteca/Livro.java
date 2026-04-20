package biblioteca;

import java.time.LocalDate;
import java.util.Objects;

public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;
    private LocalDate dataDevolucao;
    private String idUsuarioEmprestado;

    public Livro(String id, String titulo, String autor, String isbn) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
        this.idUsuarioEmprestado = null;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getIdUsuarioEmprestado() {
        return idUsuarioEmprestado;
    }

    public void setIdUsuarioEmprestado(String idUsuarioEmprestado) {
        this.idUsuarioEmprestado = idUsuarioEmprestado;
    }

    @Override
    public String toString() {
        return String.format("Livro{id='%s', titulo='%s', autor=%s, isbn='%s', disponivel=%s}",
                id, titulo, autor, isbn, disponivel);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(id, livro.id) && Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, isbn);
    }
}

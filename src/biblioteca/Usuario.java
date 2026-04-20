package biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String telefone;
    private List<String> idLivrosEmprestados;

    public Usuario(String id, String nome, String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.idLivrosEmprestados = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<String> getIdLivrosEmprestados() {
        return idLivrosEmprestados;
    }

    public void adicionarlivro(String livroId){
        idLivrosEmprestados.add(livroId);
    }

    public void removerLivro(String livroId){
        idLivrosEmprestados.remove(livroId);
    }

    public int getQuantidadeLivrosEmprestado(){
        return idLivrosEmprestados == null ? 0 : idLivrosEmprestados.size();
    }

    public boolean possuilivrosEmprestados(String livroId){
        return idLivrosEmprestados.contains(livroId);
    }

    @Override
    public String toString() {
        return String.format("Usuario{id='%s', nome='%s', email='%s', telefone='%s', livrosEmprestados=%d}",
                id, nome, email, telefone, idLivrosEmprestados.size());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id) && Objects.equals(email, usuario.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }
}

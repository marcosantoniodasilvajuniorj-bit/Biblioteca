package biblioteca;

import biblioteca.exepitions.DevolucaoAtrasadaExeption;
import biblioteca.exepitions.LivroNaoDisponivelExeption;
import biblioteca.exepitions.LivrosNaoEncontradoExeption;
import biblioteca.exepitions.UsuarioNaoEncontradoExeption;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Biblioteca {
    private Map<String, Livro> livros;
    private Map<String, Usuario> usuarios;
    private static final int PRAZO_EMPRESTADO_DIAS = 14;

    public Biblioteca() {
        this.livros = new HashMap<>();
        this.usuarios = new HashMap<>();
    }

    // metodos para gerenciar livros
    public void adicionarLivro(Livro livro){
        livros.put(livro.getId(), livro);
        System.out.println("Livro adicionado com sucesso: " + livro.getTitulo());
    }

    public void removerLivro(String id) throws LivrosNaoEncontradoExeption {
        if (!livros.containsKey(id)){
            throw new LivrosNaoEncontradoExeption("Livro com ID " + id + "nao encontrado.");
        }

        Livro livro = livros.get(id);
        if (!livro.isDisponivel()){
            System.out.println("Nao e possivel remover livro emprestado: " + livro.getTitulo());
            return;
        }

        Livro livroRemovido = livros.remove(id);
        System.out.println("Livro removido: " + livroRemovido.getTitulo());
    }

    //metodos para gerenciar usuarios
    public void adicionarUsuario(Usuario usuario){
        usuarios.put(usuario.getId(), usuario);
        System.out.println("usuario adicionado: " + usuario.getNome());
    }

    public void removerUsuario(String id) throws UsuarioNaoEncontradoExeption{
        if (!usuarios.containsKey(id)){
            throw new UsuarioNaoEncontradoExeption("Usuario com ID" + id + " nao encontrado");
        }

        Usuario usuario = usuarios.get(id);
        if (usuario.getQuantidadeLivrosEmprestado() > 0){
            System.out.println("Nao e possivel remover usuario com livros emprestados: " + usuario.getNome());
            return;
        }

        Usuario usuarioRemovido = usuarios.remove(id);
        System.out.println("Usuario removido: " + usuarioRemovido.getNome());
    }

    // metodo de emprestimo
    public void emprestarLivro(String livroId, String usuarioId)
            throws LivrosNaoEncontradoExeption, UsuarioNaoEncontradoExeption, LivrosNaoEncontradoExeption, LivroNaoDisponivelExeption {

        Livro livro = livros.get(livroId);
        if (livro == null){
            throw new LivrosNaoEncontradoExeption("Livro com ID " + livroId + " nao encontrado.");
        }

        Usuario usuario = usuarios.get(usuarioId);
        if (usuario == null){
            throw new UsuarioNaoEncontradoExeption("Usuario com ID " + usuarioId + "nao encontrado.");
        }

        if (!livro.isDisponivel()){
            throw new LivroNaoDisponivelExeption("O livro" + livro.getTitulo() + " nao esta disponivel.");
        }

        //realizar emprestimo
        livro.setDisponivel(false);
        livro.setDataDevolucao(LocalDate.now().plusDays(PRAZO_EMPRESTADO_DIAS));
        livro.setIdUsuarioEmprestado(usuarioId);
        usuario.adicionarlivro(livroId);

        System.out.printf("emprestimo realizado: %s -> %s. Data Devoluçao: %s%n",
                livro.getTitulo(),usuario.getNome(),livro.getDataDevolucao());
    }

    //metodo devoluçao
    public void devolverLivro(String livroId, String usuarioId)
        throws LivrosNaoEncontradoExeption,UsuarioNaoEncontradoExeption, DevolucaoAtrasadaExeption{

        Livro livro = livros.get(livroId);
        if (livro == null){
            throw new LivrosNaoEncontradoExeption("Livro com ID" + usuarioId + "nao encontrado.");
        }

        Usuario usuario = usuarios.get(usuarioId);
        if (usuario == null) {
            throw new UsuarioNaoEncontradoExeption("Usuário com ID " + usuarioId + " não encontrado.");
        }

        if (livro.isDisponivel()) {
            System.out.println("Este livro já está disponível na biblioteca.");
            return;
        }

        // verificar se o livro pertence ao usuario
        if (!usuario.possuilivrosEmprestados(livroId)) {
            System.out.println("Este livro nao esta emprestado para este usuario.");
            return;
        }

        LocalDate hoje = LocalDate.now();
        LocalDate dataPrevista = livro.getDataDevolucao();

        // vericar atraso
        if (hoje.isAfter(dataPrevista)){
            throw new DevolucaoAtrasadaExeption(livro.getTitulo(), usuario.getNome(),
                    dataPrevista,hoje);
        }

        // Realizar devoluçao
        livro.setDisponivel(true);
        livro.setDataDevolucao(null);
        livro.setIdUsuarioEmprestado(null);
        usuario.removerLivro(livroId);

        System.out.printf("Devoluçao realizada: %s devolvido por %s%n",
                livro.getTitulo(), usuario.getNome());
    }

    // Stream para filtrar livros disponiveis
    public List<Livro> filtrarLivrosDisponiveis(){
        return livros.values().stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());
    }

    // Stream para filtrar livros por autor
    public List<Livro> filtrarLivrosPorAutor(String autor){
        return livros.values().stream()
                .filter(livro -> livro.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Stream para filtrar livros emprestados
    public List<Livro> filtrarLivrosEmprestados(){
        return livros.values().stream()
                .filter(livro -> !livro.isDisponivel())
                .collect(Collectors.toList());
    }

    // Stream para listar livros emprestados por usuarios (retorna objetos livro completos)
    public List<Livro> listarLivrosEmprestadosPorUsuarios(String usuarioId)
        throws UsuarioNaoEncontradoExeption {

        Usuario usuario = usuarios.get(usuarioId);
        if (usuario == null){
            throw new UsuarioNaoEncontradoExeption(" Usuario com ID " + usuarioId + " nao encontrado.");
        }
        return usuario.getIdLivrosEmprestados().stream()
                .map(livros::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    // Metodo para verificar livros com atraso
    public List<Livro> verificarLivrosAtrasados() {
        LocalDate hoje = LocalDate.now();

        return livros.values().stream()
                .filter(livro -> !livro.isDisponivel() && livro.getDataDevolucao() != null)
                .filter(livro -> hoje.isAfter(livro.getDataDevolucao()))
                .collect(Collectors.toList());
    }

    // Metodo para calcular multas
    public double calcularMulta(String livroId) throws LivrosNaoEncontradoExeption{
        Livro livro = livros.get(livroId);
        if (livro == null){
            throw new LivrosNaoEncontradoExeption("Livro com Id" + livroId + "nao encontrado");
        }

        if (livro.isDisponivel() || livro.getDataDevolucao() ==  null){
            return 0.0;
        }

        LocalDate hoje = LocalDate.now();
        if (hoje.isAfter(livro.getDataDevolucao())){
            long diasAtraso = ChronoUnit.DAYS.between(livro.getDataDevolucao(), hoje);
            return diasAtraso * 2.0;
        }
        return 0.0;
    }

    // Metodo para exibir estatisticas
    public void exibirEstatisticas(){
        long totallivros = livros.size();
        long livrosDisponiveis = filtrarLivrosDisponiveis().size();
        long livrosEmprestados = filtrarLivrosEmprestados().size();
        long livrosAtrasados = verificarLivrosAtrasados().size();

        System.out.println("\n===== ESTATISTICAS DA BIBLIOTECA =====");
        System.out.println("Total de livros: " + totallivros);
        System.out.println("Livros Disponiveis: " + livrosDisponiveis);
        System.out.println("Livros Emprestados: " + livrosEmprestados);
        System.out.println("Livros com atraso: " + livrosAtrasados);
        System.out.println("Total de usuarios: " + usuarios.size());

        double mediaLivrosPorUsuario = usuarios.isEmpty() ? 0 :
                usuarios.values().stream()
                        .mapToInt(Usuario::getQuantidadeLivrosEmprestado)
                        .average()
                        .orElse(0);
        System.out.printf("Média de livros por usuário: %.2f%n", mediaLivrosPorUsuario);
    }

    public Map<String, Livro> getLivros() {
        return livros;
    }

    public Map<String, Usuario> getUsuarios() {
        return usuarios;
    }
}

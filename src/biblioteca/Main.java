package biblioteca;
import biblioteca.exepitions.*;
import java.util.List;

public class Main {
    static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        //adicionando livros

        Livro livro1 = new Livro("l001","O peregrino","John Bunyan","978-65-87817-94-1");
        Livro livro2 = new Livro("l002","A revolução dos bichos","George Orwell","968-65-5552-185-6");
        Livro livro3 = new Livro("l003","O Principe","Nicolau maquiavel","968-65-5552-550-2");
        Livro livro4 = new Livro("l004","1984","George Orwell","968-65-5552-226-6");

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarLivro(livro4);

        // Adicionando usuários
        Usuario usuario1 = new Usuario("U001", "João Silva", "joao@email.com", "(11) 99999-9999");
        Usuario usuario2 = new Usuario("U002", "Maria Santos", "maria@email.com", "(11) 88888-8888");
        Usuario usuario3 = new Usuario("U003", "Pedro Oliveira", "pedro@email.com", "(11) 77777-7777");

        biblioteca.adicionarUsuario(usuario1);
        biblioteca.adicionarUsuario(usuario2);
        biblioteca.adicionarUsuario(usuario3);

        // Testando Streams - Filtrar livros disponíveis
        System.out.println("\n=== LIVROS DISPONÍVEIS ===");
        List<Livro> disponiveis = biblioteca.filtrarLivrosDisponiveis();
        disponiveis.forEach(System.out::println);

        // Realizando empréstimos
        System.out.println("\n=== REALIZANDO EMPRÉSTIMOS ===");
        try {
            biblioteca.emprestarLivro("l001", "U001");
            biblioteca.emprestarLivro("l003", "U002");
            biblioteca.emprestarLivro("l004", "U001");
        } catch (Exception e) {
            System.err.println("Erro no empréstimo: " + e.getMessage());
        }

        // Testando Streams após empréstimos
        System.out.println("\n=== LIVROS EMPRESTADOS ===");
        List<Livro> emprestados = biblioteca.filtrarLivrosEmprestados();
        emprestados.forEach(System.out::println);

        // Testando filtro por autor
        System.out.println("\n=== LIVROS DE MACHADO DE ASSIS ===");
        List<Livro> machadoLivros = biblioteca.filtrarLivrosPorAutor("Machado de Assis");
        machadoLivros.forEach(System.out::println);

        // Testando listagem de livros por usuário
        System.out.println("\n=== LIVROS EMPRESTADOS PARA JOÃO ===");
        try {
            List<Livro> livrosJoao = biblioteca.listarLivrosEmprestadosPorUsuarios("U001");
            livrosJoao.forEach(System.out::println);
        } catch (UsuarioNaoEncontradoExeption e) {
            System.err.println(e.getMessage());
        }

        // Testando devolução sem atraso
        System.out.println("\n=== REALIZANDO DEVOLUÇÃO ===");
        try {
            biblioteca.devolverLivro("l002", "U002");
        } catch (Exception e) {
            System.err.println("Erro na devolução: " + e.getMessage());
        }

        // Simulando atraso (em um sistema real, isso seria verificado pela data atual)
        System.out.println("\n=== VERIFICANDO LIVROS ATRASADOS ===");
        List<Livro> atrasados = biblioteca.verificarLivrosAtrasados();
        if (atrasados.isEmpty()) {
            System.out.println("Nenhum livro com atraso.");
        } else {
            atrasados.forEach(livro -> {
                System.out.println("Livro atrasado: " + livro.getTitulo());
                try {
                    double multa = biblioteca.calcularMulta(livro.getId());
                    System.out.println("Multa: R$ " + multa);
                } catch (LivrosNaoEncontradoExeption e) {
                    System.err.println(e.getMessage());
                }
            });
        }

        // Exibindo estatísticas
        biblioteca.exibirEstatisticas();

        // Demonstração de exceção personalizada com atraso
        System.out.println("\n=== SIMULAÇÃO DE ATRASO NA DEVOLUÇÃO ===");
        // Nota: Para simular um atraso real, seria necessário alterar a data do sistema
        // ou modificar o código para usar uma data fixa para testes
        System.out.println("(Para testar a exceção de atraso, modifique a data do sistema ou implemente um mecanismo de teste)");
    }
}





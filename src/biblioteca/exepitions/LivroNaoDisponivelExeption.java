package biblioteca.exepitions;

public class LivroNaoDisponivelExeption extends Exception {
    public LivroNaoDisponivelExeption(String mensagem){
        super(mensagem);
    }
}

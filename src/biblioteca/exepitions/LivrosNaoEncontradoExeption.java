package biblioteca.exepitions;

public class LivrosNaoEncontradoExeption extends Exception{
    public LivrosNaoEncontradoExeption(String mensagem){
        super(mensagem);
    }
}

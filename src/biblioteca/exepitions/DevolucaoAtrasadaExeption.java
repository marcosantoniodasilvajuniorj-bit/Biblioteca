package biblioteca.exepitions;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DevolucaoAtrasadaExeption extends Exception {
    private String livroTitulo;
    private String usuarioNome;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private long diasAtraso;

    public DevolucaoAtrasadaExeption(String livroTitulo, String usuarioNome,
                                     LocalDate dataPrevista, LocalDate dataDevolucao){
        super(String.format("Devoluçao atrasada! Livro: '%s' | Usuario: '%s' | " +
                "Data prevista: %s | Data Devoluçao: %s | Dias de Atraso: %d",
                livroTitulo, usuarioNome,dataPrevista,dataDevolucao,
                ChronoUnit.DAYS.between(dataPrevista,dataDevolucao)));
        this.livroTitulo = livroTitulo;
        this.usuarioNome = usuarioNome;
        this.dataPrevista = dataPrevista;
        this.dataDevolucao = dataDevolucao;
        this.diasAtraso = ChronoUnit.DAYS.between(dataPrevista,dataDevolucao);
    }

    public String getLivroTitulo() {
        return livroTitulo;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public long getDiasAtraso() {
        return diasAtraso;
    }
}

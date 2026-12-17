import java.time.LocalDate;

class Emprestimo {
    private Membro membro;
    private Exemplar exemplar;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private boolean ativo;

    public Emprestimo(Membro membro, Exemplar exemplar, LocalDate dataRetirada) {
        this.membro = membro;
        this.exemplar = exemplar;
        this.dataRetirada = dataRetirada;
        this.dataPrevistaDevolucao = dataRetirada.plusDays(14);
        this.ativo = true;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
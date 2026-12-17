class Exemplar {
    private String codigoPatrimonio;
    private EstadoConservacao estadoConservacao;
    private boolean disponivel;
    private Livro livro;

    public Exemplar(String codigoPatrimonio, EstadoConservacao estadoConservacao, boolean disponivel, Livro livro) {
        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConservacao = estadoConservacao;
        this.disponivel = disponivel;
        this.livro = livro;
    }

    public boolean estaElegivelParaEmprestimo() {
        return disponivel && estadoConservacao != EstadoConservacao.DANIFICADO;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
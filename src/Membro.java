public class Membro extends Usuario{
    private String matricula;
    private TipoMembro tipoMembro;
    private int emprestimosAtivos;
    private static final int LIMITE_EMPRESTIMOS = 3;

    public Membro(int id, String nome, boolean cadastroValido, String matricula, TipoMembro tipoMembro, int emprestimosAtivos) {
        super(id, nome, cadastroValido);
        this.matricula = matricula;
        this.tipoMembro = tipoMembro;
        this.emprestimosAtivos = emprestimosAtivos;
    }

    public boolean podeSolicitarEmprestimo() {
        return cadastroValido && emprestimosAtivos < LIMITE_EMPRESTIMOS;
    }

    public String getMatricula() {
        return matricula;
    }
}
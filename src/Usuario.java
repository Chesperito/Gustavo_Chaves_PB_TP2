public class Usuario {
    protected int id;
    protected String nome;
    protected boolean cadastroValido;

    public Usuario(int id, String nome, boolean cadastroValido) {
        this.id = id;
        this.nome = nome;
        this.cadastroValido = cadastroValido;
    }

    public boolean isCadastroValido() {
        return cadastroValido;
    }
}

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. Cadastro de livros e exempplarres ====");
        Livro livro1 = new Livro("Revolução dos bixos", "George Orwell", "78-0132350884");

        Exemplar ex1 = new Exemplar("PAT-001", EstadoConservacao.BOM, true, livro1);
        Exemplar ex2 = new Exemplar("PAT-002", EstadoConservacao.DANIFICADO, true, livro1);

        livro1.adicionarExemplar(ex1);
        livro1.adicionarExemplar(ex2);

        System.out.println("Livro: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Exemplares dispovíveis : " + livro1.getExemplares().size());
        System.out.println("PAT-001 esta elefivel para empréstimo?: " + ex1.estaElegivelParaEmprestimo());
        System.out.println("PAT-002 esta elefivel para empréstimo?: " + ex2.estaElegivelParaEmprestimo());

        System.out.println("\n=== 2. TESTE DE MEMBRO E LIMITE DE EMPRÉSTIMOS ===");
        Membro membroValido = new Membro(1, "Ana Silva", true, "MAT-101", TipoMembro.ALUNO, 2);
        Membro membroNoLimite = new Membro(2, "Carlos Souza", true, "MAT-102", TipoMembro.PROFESSOR, 3);
        Membro membroInvalido = new Membro(3, "Marina Lima", false, "MAT-103", TipoMembro.FUNCIONARIO, 0);
        System.out.println("Ana pode solicitar empréstimo? " + membroValido.podeSolicitarEmprestimo());
        System.out.println("Carlos pode solicitar empréstimo? " + membroNoLimite.podeSolicitarEmprestimo());
        System.out.println("Marina pode solicitar empréstimo? " + membroInvalido.podeSolicitarEmprestimo());

        System.out.println("\n=== 3. REGISTRO DE EMPRÉSTIMO (PRAZO DE 14 DIAS) ===");
        if (membroValido.podeSolicitarEmprestimo() && ex1.estaElegivelParaEmprestimo()) {
            LocalDate dataRetirada = LocalDate.now();
            Emprestimo emprestimo1 = new Emprestimo(membroValido, ex1, dataRetirada);
            ex1.setDisponivel(false);
            System.out.println("Empréstimo realizado para: " + membroValido.getMatricula());
            System.out.println("Exemplar: " + ex1.getCodigoPatrimonio());
            System.out.println("Data da retirada: " + dataRetirada);
            System.out.println("Data prevista de devolução: " + emprestimo1.getDataPrevistaDevolucao());
            System.out.println("Empréstimo ativo? " + emprestimo1.isAtivo());
            System.out.println("PAT-001 disponível após empréstimo? " + ex1.estaElegivelParaEmprestimo());
        } else {
            System.out.println("Não foi possível realizar o empréstimo.");
        }
    }
}
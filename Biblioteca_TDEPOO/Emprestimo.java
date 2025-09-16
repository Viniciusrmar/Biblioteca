import java.time.LocalDate;
import Biblioteca.Livro;
import Biblioteca.Usuario;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmpretimo;
    private LocalDate dataDevolucao;
    private boolean ativo;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = this.dataEmprestimo.plusDays(usuario.getPrazoDevolucao());
        this.ativo = true;

        livro.emprestar(); // tira um do estoque
    }

    public void devolver() {
        if (ativo) {
            livro.devolver();
            ativo = false;
        }
    }

    public boolean isAtivo() { return ativo; }
    public Usuario getUsuario() {return usuario; }
    public Livro getLivro() { return livro; }

    @Override
    public String toString() {
        return "Livro: " +livro.getTitulo() +
        " | Usuario: " + usuario.getNome() +
        " | Data Empréstimo: " + dataEmprestimo +
        " | Data Devolução: " + dataDevolucao +
        " | Ativo: " + ativo;
    }
}

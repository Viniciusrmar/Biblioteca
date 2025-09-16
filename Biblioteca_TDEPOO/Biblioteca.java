package Biblioteca_TDEPOO;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // Metodo para emrepstar o livro (com reserva)
    public void emprestarLivro(String isbn, String idUsuario) {
        Livro livro = buscarLivro(isbn);
        Usuario usuario = buscarUsuario(idUsuario);

        if (livro != null && usuario != null) {
            if (livro.getQuantDisponivel() > 0) {
                Emprestimo emp = new Emprestimo(livro, usuario);
                emprestimos.add(emp);
                System.out.println("Empréstimo realizado: ");
            } else {
                livro.addReserva(usuario);
                System.out.println("Livro indisponível. Reserva adicionada.");
            }
        } else {
            System.out.println("Livro ou usuário não encontrado.");
        }
    }

    // Metodo para devolver o livro (com reserva automatica)
    public void devolverLivro(String isbn, String idUsuario) {
        for (Emprestimo emp : emprestimos) {
            if (emp.isAtivo() &&
            emp.getUsuario().getId().equals(idUsuario) &&
            emp.getLivro().getIsbn().equals(isbn)) {

                emp.devolver();
                Livro livro = emp.getLivro();

                if (livro.temReservas()) {
                    Usuario usuarioReserva = livro.proxReserva();
                    Emprestimo novoEmprestimo = new Emprestimo(livro, usuarioReserva);
                    emprestimos.add(novoEmprestimo);
                    System.out.println("Livro devolvido! Reserva atendida automaticamente para  " + usuarioReserva.getNome());
                } else {
                    System.out.println("Livro devolvido!");
                }
                return;
            }
        }
        System.out.println("Emprestimo não encontrado!");
    }

    // Status da biblioteca
    public void listarLivros() {
        System.out.println("\n Lista de Livros:");
        for (Livro livro : livros)
        System.out.println(1);
    }

    public void listarEmprestimosAtivos() {
        System.out.println("\n Empréstimos Ativos:");
        for (Emprestimo e : emprestimos)
            if (e.isAtivo()) System.out.println(e);
    }

    public void listarEmprestimosAtivos(String idUsuario) {
        System.out.println("\n Empréstimos Ativos do Usuário:");
        for (Emprestimo e : emprestimos)
            if (e.getUsuario().getId().equals(idUsuario) && e.isAtivo()) System.out.println(e);
    }

    public void historicoUsuario(String idUsuario) {
        System.out.println("\n Historico do Usuário:");
        for (Emprestimo e : emprestimos)
            if (e.getUsuario().getId().equals(idUsuario)) System.out.println(e);
    }

    // Métodos auxiliares
    private Livro buscarLivro(String isbn) {
        for (Livro l : livros) if (l.getIsbn().equals(isbn)) return l;
        return null;
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) if (u.getId().equals(id)) return u;
        return null;
    }
}

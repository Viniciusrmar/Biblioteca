package Biblioteca_TDEPOO;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        // Cadastrando alguns livros
        biblioteca.cadastrarLivro(new Livro("Percy Jackson", "Rick Riordan", 2005,"9780786838653", 1));
        biblioteca.cadastrarLivro(new Livro("The Witcher", "Andrzej Sapkowski", 2008, "9780575084841", 2));

        // Cadastrando usuarios
        biblioteca.cadastrarUsuario(new Aluno("Vinicius", "A01"));
        biblioteca.cadastrarUsuario(new Professor("Mateus", "P01"));
        biblioteca.cadastrarUsuario(new Aluno("Pedro", "A02"));

        // lista livros
        biblioteca.listarLivros();

        // Emprestimos
        biblioteca.emprestarLivro("9780786838653", "A01"); // Percy Jackson - Vinicius
        biblioteca.emprestarLivro("9780786838653", "P01"); // Percy Jackson - Mateus (reserva)
        biblioteca.emprestarLivro("9780575084841", "A02"); // The Witcher - Pedro

        biblioteca.listarEmprestimosAtivos();

        // Devolucao (reserva automatica)
        biblioteca.devolverLivro("9780786838653", "A01"); // Percy Jackson - Vinicius (reserva para Mateus)

        biblioteca.listarEmprestimosAtivos();
        biblioteca.historicoUsuario("P01"); // Historico do Mateus
        biblioteca.historicoUsuario("A02"); // Historico do Pedro
    }
}

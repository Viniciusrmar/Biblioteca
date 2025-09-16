import java.util.LinkedList;
import java.util.Queue;
import java.util.Queue;
import java.util.LinkedList;
import Biblioteca.Usuario;

public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private String isbn;
    private int quantDisponivel;
    private Queue<Usuario> reservas; // Fila de reservas

    public Livro(String titulo, String autor, int ano, String isbn, int quantDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.isbn = isbn;
        this.quantDisponivel = quantDisponivel;
        this.reservas = new LinkedList<>();
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
    public String getIsbn() { return isbn; }
    public int getQuantDisponivel() { return quantDisponivel; }

    public void setQuantDisponivel(int quantDisponivel) {
        this.quantDisponivel = quantDisponivel;
    }

    public void emprestar() {
        if (quantDisponivel > 0) {
            quantDisponivel--;
        } else {
            System.out.println("Livro indiponível para empréstimo.");
        }
    }

    public void devolver() {
        quantDisponivel++;
    }

    // Métodos de reserva para o Livro
    public void addReserva(Usuario usuario) {
        reservas.add(usuario);
    }

    public Usuario proxReserva() {
        return reservas.poll(); //pega o proximo da fila
    }

    public boolean temReservas() {
        return !reservas.isEmpty();
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + ano + ") | ISBN: " + isbn + 
        " | Disponivel: " + quantDisponivel + 
        " | Reservas; " + reservas.size();
    }
}
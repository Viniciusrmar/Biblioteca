public class Aluno extends Usuario {
import Biblioteca.Usuario;
    public Aluno(String nome, String id) {
        super(nome, id);
    }

    @Override
    public int getPrazoDevolucao() {
        return 7; // 7 dias
    }
}
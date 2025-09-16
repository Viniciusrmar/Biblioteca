package Biblioteca_TDEPOO;

public class Aluno extends Usuario {

    public Aluno(String nome, String id) {
        super(nome, id);
    }

    @Override
    public int getPrazoDevolucao() {
        return 7; // 7 dias
    }
}
package Biblioteca_TDEPOO;

public class Professor extends Usuario {
    public Professor(String nome, String id) {
        super(nome, id);
    }

    @Override
    public int getPrazoDevolucao() {
        return 14; //14 dias
    }
}

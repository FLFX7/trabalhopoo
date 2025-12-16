package br.com.estadio;

public class Administrador extends Usuario {

    public Administrador(String nome, String email) {
        super(nome, email);
    }

    public void gerenciarEvento(Evento evento) {
        System.out.println("Administrador " + nome + " gerenciando evento: " + evento);
    }
}

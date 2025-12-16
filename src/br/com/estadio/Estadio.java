package br.com.estadio;

import java.util.ArrayList;
import java.util.List;

public class Estadio {
    private String nome;
    private String localizacao;
    private int capacidadeTotal;
    private List<Evento> eventos;

    public Estadio(String nome, String localizacao, int capacidadeTotal) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.capacidadeTotal = capacidadeTotal;
        this.eventos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarEvento(Evento evento) {
        eventos.add(evento);
    }

    public List<Evento> getEventos() {
        return eventos;
    }

    public String obterRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("Relatório do Estádio ").append(nome).append(":\n");
        relatorio.append("Localização: ").append(localizacao).append("\n");
        relatorio.append("Capacidade Total: ").append(capacidadeTotal).append("\n");
        relatorio.append("Eventos:\n");

        for (Evento evento : eventos) {
            relatorio.append("- ").append(evento.getNome())
                    .append(" (").append(evento.getData()).append(" às ")
                    .append(evento.getHorario()).append(")\n");
            relatorio.append("  Bilhetes Vendidos: ").append(evento.getBilhetesVendidos().size()).append("\n");
        }
        return relatorio.toString();
    }
}




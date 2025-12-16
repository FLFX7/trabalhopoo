package br.com.estadio;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    private String nome;
    private String data;
    private String horario;
    private List<Bilhete> bilhetesVendidos;

    public Evento(String nome, String data, String horario) {
        this.nome = nome;
        this.data = data;
        this.horario = horario;
        this.bilhetesVendidos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }

    public List<Bilhete> getBilhetesVendidos() {
        return bilhetesVendidos;
    }

    public void venderBilhete(Bilhete bilhete, Cliente cliente) {
        bilhetesVendidos.add(bilhete);
        System.out.println(cliente.getNome() + " comprou o bilhete: " + bilhete);
    }
}



package br.com.estadio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estadio estadio = null;
        List<Bilhete> bilhetesVendidos = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== Sistema de Gerenciamento do Estádio ===");
            System.out.println("1. Cadastrar Estádio");
            System.out.println("2. Cadastrar Evento");
            System.out.println("3. Vender Bilhete");
            System.out.println("4. Relatórios");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    estadio = cadastrarEstadio(scanner);
                    break;
                case 2:
                    if (estadio == null) {
                        System.out.println("Por favor, cadastre um estádio primeiro!");
                    } else {
                        cadastrarEvento(scanner, estadio);
                    }
                    break;
                case 3:
                    if (estadio == null || estadio.getEventos().isEmpty()) {
                        System.out.println("Por favor, cadastre um estádio e eventos antes de vender bilhetes!");
                    } else {
                        venderBilhete(scanner, estadio, bilhetesVendidos);
                    }
                    break;
                case 4:
                    if (estadio == null) {
                        System.out.println("Por favor, cadastre um estádio primeiro!");
                    } else {
                        exibirRelatorios(scanner, estadio, bilhetesVendidos);
                    }
                    break;
                case 5:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 5);
    }

    private static Estadio cadastrarEstadio(Scanner scanner) {
        System.out.print("Digite o nome do estádio: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a localização do estádio: ");
        String localizacao = scanner.nextLine();
        System.out.print("Digite a capacidade do estádio: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine();

        Estadio estadio = new Estadio(nome, localizacao, capacidade);
        System.out.println("Estádio cadastrado com sucesso!");
        return estadio;
    }

    private static void cadastrarEvento(Scanner scanner, Estadio estadio) {
        System.out.print("Digite o nome do evento: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a data do evento (dd/mm/aaaa): ");
        String data = scanner.nextLine();
        System.out.print("Digite o horário do evento (hh:mm): ");
        String horario = scanner.nextLine();

        Evento evento = new Evento(nome, data, horario);
        estadio.adicionarEvento(evento);
        System.out.println("Evento cadastrado com sucesso!");
    }

    private static void venderBilhete(Scanner scanner, Estadio estadio, List<Bilhete> bilhetesVendidos) {
        System.out.println("Eventos disponíveis:");
        List<Evento> eventos = estadio.getEventos();
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println((i + 1) + ". " + eventos.get(i).getNome());
        }
        System.out.print("Escolha o evento para o qual deseja comprar um bilhete: ");
        int eventoIndex = scanner.nextInt() - 1;
        scanner.nextLine();

        if (eventoIndex < 0 || eventoIndex >= eventos.size()) {
            System.out.println("Evento inválido!");
            return;
        }

        Evento evento = eventos.get(eventoIndex);
        System.out.print("Digite o nome do cliente: ");
        String clienteNome = scanner.nextLine();
        System.out.print("Digite o setor do bilhete: ");
        String setor = scanner.nextLine();
        System.out.print("Digite o número do assento: ");
        int assento = scanner.nextInt();
        System.out.print("Digite o preço do bilhete: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Cliente cliente = new Cliente(clienteNome);
        Bilhete bilhete = new Bilhete(setor, assento, preco);
        bilhetesVendidos.add(bilhete);
        System.out.println("Bilhete vendido para " + cliente.getNome() + " com sucesso!");
    }

    private static void exibirRelatorios(Scanner scanner, Estadio estadio, List<Bilhete> bilhetesVendidos) {
        System.out.println("\n=== Relatórios ===");
        System.out.println("1. Listar eventos do estádio");
        System.out.println("2. Listar bilhetes vendidos");
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                System.out.println("Eventos no estádio " + estadio.getNome() + ":");
                for (Evento evento : estadio.getEventos()) {
                    System.out.println(evento);
                }
                break;
            case 2:
                System.out.println("Bilhetes vendidos:");
                for (Bilhete bilhete : bilhetesVendidos) {
                    System.out.println(bilhete);
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}




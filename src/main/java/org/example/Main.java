package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.model.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        inicio();
    }

    public static void inicio(){

        boolean sair = false;

        System.out.println("----- MENU LOCADORA DE FILMES -----\n" +
                "1. Cadastrar cliente\n" +
                "2. Cadastrar filme\n" +
                "3. Realizar aluguel\n" +
                "4. Devolver filme\n" +
                "5. Listar todos os clientes\n" +
                "6. Listar todos os filmes\n" +
                "7. Listar todos os aluguéis\n" +
                "8. Listar aluguéis pendentes\n" +
                "9. Listar filmes por cliente\n" +
                "10. Listar clientes por filme\n" +
                "0. Sair");

        int opcao = LER.nextInt();
        LER.nextLine();

        switch (opcao){
            case 1: {
                cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;
            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                listarClientes();
                break;
            }
            case 6: {
                listarFilmes();
                 break;
            }
            case 7: {
                listarAlugueis();
                break;
            }
            case 8: {
                listarAlugueisPendentes();
                break;
            }
            case 9: {
                listarFilmesPorClientes();
                break;
            }
            case 10: {
                listarClientesPorFilmes();
                break;
            }
            case 0:{
                sair = true;
                break;
            }
        }
        if(!sair){
            inicio();
        }
    }
    public static void cadastrarCliente(){
        System.out.println("Digite o nome do cliente: ");
        String nome = LER.nextLine();

        System.out.println("Digite o email do cliente: ");
        String email = LER.nextLine();

        Cliente cliente = new Cliente(nome,email);
        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(cliente);
    }

    public static void cadastrarFilme(){
        System.out.println("Digite o títlo do filme: ");
        String titulo = LER.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = LER.nextLine();

        System.out.println("Digite o ano de lançamento do filme: ");
        int anoLancamento = LER.nextInt();
        LER.nextLine();

        Filme filme = new Filme(titulo,genero, anoLancamento);
        FilmeDAO dao = new FilmeDAO();
        dao.cadastrarFilme(filme);
    }

    public static void alugarFilme(){

        ClienteDAO dao = new ClienteDAO();

        List<Cliente> clientes = dao.listarClientes();

        for(Cliente cliente : clientes){
            System.out.println("Id: " + cliente.getId() + "  ||  Nome do cliente: " + cliente.getNome() + "  ||  Email: " + cliente.getEmail());
        }

        System.out.println("Digite o id do cliente que irá fazer a locação: ");
        int id = LER.nextInt();
        LER.nextLine();

        FilmeDAO filmeDAO = new FilmeDAO();

        List<Filme> filmes = filmeDAO.listarFilmes();

        for(Filme filme : filmes){
            System.out.println("Id: " + filme.getId() + "  || Titulo: " + filme.getTitulo() + "  || Gênero: " + filme.getGenero());
        }

        System.out.println("Digite o id do filme que será alugado: ");
        int idFilme = LER.nextInt();
        LER.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(id, idFilme, data, null);

        AluguelDAO aluguelDAO = new AluguelDAO();

        aluguelDAO.cadastrarAluguel(aluguel);

    }

    public static void devolverFilme(){

        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.ListarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("IdAluguel: " + devolucao.getId() + "  ||  Título Filme: " + devolucao.getTituloFilme() + "  ||  Cliente: " + devolucao.getNomeCliente() + "  || Data aluguel: " + devolucao.getDataAluguel());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        System.out.println("Digite o id do aluguel que deseja devolver: ");
        int idAluguel = LER.nextInt();
        LER.nextLine();

        aluguelDAO.registroDevolucao(idAluguel);

    }

    public static void listarClientes(){
        ClienteDAO dao = new ClienteDAO();

        List<Cliente> clientes = dao.listarClientes();

        for(Cliente cliente : clientes){
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Id: " + cliente.getId() + "  ||  Nome do cliente: " + cliente.getNome() + "  ||  Email: " + cliente.getEmail());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    public static void listarFilmes() {
        FilmeDAO filmeDAO = new FilmeDAO();

        List<Filme> filmes = filmeDAO.listarFilmes();

        for (Filme filme : filmes) {
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Id: " + filme.getId() + "  || Titulo: " + filme.getTitulo() + "  || Gênero: " + filme.getGenero());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    public static void listarAlugueis(){
        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelListagem> alugueis = aluguelDAO.listarAlugueis();

        for(AluguelListagem aluguels: alugueis){
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("IdAluguel: " + aluguels.getId() + "  ||  Nome do cliente: " + aluguels.getNomeCliente() + "  ||  Título do filme: " + aluguels.getTituloFilme() + "  ||  Data aluguel: " + aluguels.getDataAluguel());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    public static void listarAlugueisPendentes(){
        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.ListarAlugueisDevolucoes();

        for(AluguelDevolucao devolucao : devolucoes){
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("IdAluguel: " + devolucao.getId() + "  ||  Título Filme: " + devolucao.getTituloFilme() + "  ||  Cliente: " + devolucao.getNomeCliente() + "  || Data aluguel: " + devolucao.getDataAluguel());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    public static void listarFilmesPorClientes(){
        ClienteDAO clienteDao = new ClienteDAO();
        List<Cliente> clientes = clienteDao.listarClientes();

        for(Cliente cliente : clientes){
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Id: " + cliente.getId() + "  ||  Nome do cliente: " + cliente.getNome() + "  ||  Email: " + cliente.getEmail());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        System.out.println("Digite o ID do cliente que gostaria de ver os filmes alugados:");
        int idClient = LER.nextInt();
        LER.nextLine();

        List<Filme> filmes = FilmeDAO.ListarFilmesPorCliente(idClient);

        if (!filmes.isEmpty()) {
            System.out.println("\n--- Filmes alugados pelo cliente com ID " + idClient + " ---");
            for (Filme filme : filmes) {
                System.out.println("Título: " + filme.getTitulo() + " | Gênero: " + filme.getGenero() + " | Ano: " + filme.getAnoLancamento());
            }
        } else {
            System.out.println("\nNão foram encontrados filmes alugados para o cliente com ID " + idClient);
        }
    }

    public static void listarClientesPorFilmes(){
        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        for (Filme filme : filmes) {
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("Id: " + filme.getId() + "  || Titulo: " + filme.getTitulo() + "  || Gênero: " + filme.getGenero());
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        }

        System.out.println("Digite o ID do filme que gostaria de ver os clientes que o alugaram: ");
        int idFilm = LER.nextInt();
        LER.nextLine();

        List<Cliente> clientes = ClienteDAO.ListarClientesPorFilme(idFilm);

        if (!clientes.isEmpty()) {
            System.out.println("\n--- Clientes que alugaram o filme: ---");
            for(Cliente cliente : clientes) {
                System.out.println("Id: " + cliente.getId() + "  ||  Nome do cliente: " + cliente.getNome() + "  ||  Email: " + cliente.getEmail());
            }
        } else {
            System.out.println("\nNão foram encontrados clientes que alugaram esse filme.");
        }
    }

}
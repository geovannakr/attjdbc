package org.example.dao;

import org.example.model.Cliente;
import org.example.model.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void cadastrarCliente(Cliente cliente){
    String query = "INSERT INTO cliente (nome, email) VALUES (?,?)";

    try(Connection conn = Conexao.conectar();
    PreparedStatement stmt = conn.prepareStatement(query)){

        stmt.setString(1,cliente.getNome());
        stmt.setString(2,cliente.getEmail());
        stmt.executeUpdate();

        System.out.println("Cliente cadastrado com sucesso!");

    }catch (SQLException e){
        e.printStackTrace();
    }
    }

    public List <Cliente> listarClientes(){
        String query = "SELECT id, nome, email FROM cliente";

        List<Cliente> clientes = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Cliente cliente = new Cliente(id, nome, email);
                clientes.add(cliente);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return clientes;
    }

    public static List<Cliente> ListarClientesPorFilme(int idFilme) {
        String query = "SELECT c.id, c.nome, c.email "
                + "FROM cliente AS c "
                + "INNER JOIN aluguel AS a ON c.id = a.cliente_id "
                + "WHERE  a.filme_id = ?";

        List<Cliente> clientes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idFilme);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");

                    Cliente cliente = new Cliente(id, nome, email);
                    clientes.add(cliente);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }

    }

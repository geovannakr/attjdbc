package org.example.dao;

import org.example.model.Aluguel;
import org.example.model.AluguelDevolucao;
import org.example.model.AluguelListagem;
import org.example.model.Filme;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {

    public void cadastrarAluguel(Aluguel aluguel) {

        String query = "INSERT INTO aluguel (cliente_id, filme_id, dataAluguel) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, aluguel.getClienteId());
            stmt.setInt(2, aluguel.getFilmeID());
            stmt.setDate(3, Date.valueOf(aluguel.getDataAluguel()));
            stmt.executeUpdate();

            System.out.println("Filme alugado com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<AluguelDevolucao> ListarAlugueisDevolucoes() {
        String query = "SELECT a.id AS id\n" +
                ",f.titulo AS tituloFilme\n" +
                ",c.nome AS nomeCliente\n" +
                ",a.dataAluguel AS dataAluguel\n" +
                "FROM aluguel a\n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c\n" +
                "ON a.cliente_id = c.id\n" +
                "WHERE dataDevolucao IS NULL;";

        List<AluguelDevolucao> devolucoes = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");
                LocalDate dataAluguel = rs.getDate("DataAluguel").toLocalDate();

                AluguelDevolucao devolucao = new AluguelDevolucao(id, tituloFilme, nomeCliente, dataAluguel);
                devolucoes.add(devolucao);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return devolucoes;
    }

    public void registroDevolucao(int id){
        String query = "UPDATE aluguel SET dataDevolucao = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setDate(1,Date.valueOf(LocalDate.now()));
            stmt.setInt(2,id);
            stmt.executeUpdate();

            System.out.println("Filme devolvido com sucesso!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public  List<AluguelListagem> listarAlugueis(){
        String query = "SELECT a.id AS id\n" +
                ",f.titulo AS tituloFilme\n" +
                ",c.nome AS nomeCliente\n" +
                ",a.dataAluguel AS dataAluguel\n" +
                "FROM aluguel a\n" +
                "LEFT JOIN filme f\n" +
                "ON a.filme_id = f.id\n" +
                "LEFT JOIN cliente c\n" +
                "ON a.cliente_id = c.id\n";

        List<AluguelListagem> alugueis = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");
                LocalDate dataAluguel = rs.getDate("DataAluguel").toLocalDate();

                AluguelListagem aluguels = new AluguelListagem(id, tituloFilme, nomeCliente, dataAluguel);
                alugueis.add(aluguels);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return alugueis;
    }
}
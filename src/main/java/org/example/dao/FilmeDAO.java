package org.example.dao;

import org.example.model.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {

    public void cadastrarFilme(Filme filme) {
        String query = "INSERT INTO filme (titulo, genero, anoLancamento) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, filme.getTitulo());
            stmt.setString(2, filme.getGenero());
            stmt.setInt(3, filme.getAnoLancamento());
            stmt.executeUpdate();

            System.out.println("Filme cadastrado com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Filme> listarFilmes() {
        String query = "SELECT id, titulo, genero, anoLancamento FROM filme";
        List<Filme> filmes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int anoLancamento = rs.getInt("anoLancamento");

                Filme filme = new Filme(id, titulo, genero, anoLancamento);
                filmes.add(filme);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return filmes;
    }

    public static List<Filme> ListarFilmesPorCliente(int idCliente) {
        String query = "SELECT f.titulo, f.genero, f.anoLancamento "
                + "FROM filme AS f "
                + "INNER JOIN aluguel AS a ON f.id = a.filme_id "
                + "WHERE a.cliente_id = ?";

        List<Filme> filmes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idCliente);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    String titulo = rs.getString("titulo");
                    String genero = rs.getString("genero");
                    int anoLancamento = rs.getInt("anoLancamento");

                    Filme filme = new Filme(titulo, genero, anoLancamento);
                    filmes.add(filme);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return filmes;
    }
}
package org.example.model;

import java.time.LocalDate;

public class AluguelDevolucao extends Aluguel{
    private String tituloFilme;
    private String nomeCliente;

    public AluguelDevolucao(int clienteId, int filmeID, LocalDate dataAluguel, LocalDate dataDevolucao){
        super(clienteId, filmeID, dataAluguel, dataDevolucao);
    }

    public AluguelDevolucao(int idAluguel, String tituloFilme, String nomeCliente, LocalDate dataAluguel ){
        super(idAluguel, dataAluguel);
        this.tituloFilme = tituloFilme;
        this.nomeCliente = nomeCliente;
    }

    public String getTituloFilme() {
        return tituloFilme;
    }

    public void setTituloFilme(String tituloFilme) {
        this.tituloFilme = tituloFilme;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
}

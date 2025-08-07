package org.example.model;

import java.time.LocalDate;

public class AluguelListagem extends Aluguel{
    private String tituloFilme;
    private String nomeCliente;
    public AluguelListagem(int idAluguel, String tituloFilme, String nomeCliente, LocalDate dataAluguel ){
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
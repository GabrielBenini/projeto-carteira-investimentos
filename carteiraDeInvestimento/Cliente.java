package br.com.agibank.devsdoagi.hackaton.carteiraDeInvestimento;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Cliente {

    // Atributos
    private String nome;
    private String cpf;
    private String email;
    private List<Investimento> investimentos;

    // Construtor
    public Cliente(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.investimentos = new ArrayList<>();
    }

    // Métodos sugeridos
    public void adicionarInvestimento(Investimento inv) {
        // Adiciona investimento à lista
        investimentos.add(inv);
    }

    public double getTotalInvestido() {
    // Retorna a soma de todos os investimentos
        double soma = 0;
        for (Investimento i : investimentos) {
            soma += i.getValor();
        }
        return soma;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(getCpf(), cliente.getCpf());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getCpf());
    }

    // Getters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public List<Investimento> getInvestimentos() { return
            investimentos; }

    @Override
    public String toString() {
        return "\nCliente {" +
                "nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", email='" + email + '\'' +
                ", investimentos=" + investimentos +
                ", Total investido= R$ " + getTotalInvestido() +
                "}\n" + Style.SEPARADOR;
    }
}
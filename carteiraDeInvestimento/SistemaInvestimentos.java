package br.com.agibank.devsdoagi.hackaton.carteiraDeInvestimento;

import java.util.Map;
import java.util.HashMap;

public class SistemaInvestimentos {

    // Atributos
    private Map<String, Cliente> clientes; // chave = CPF

    // Construtor
    public SistemaInvestimentos() {
        clientes = new HashMap<>();
    }

    // Métodos sugeridos
    public void cadastrarCliente(Cliente cliente) {
        // Adiciona cliente no map, verifica duplicidade de CPF
        if (clientes.get(cliente.getCpf()) == null) {
            clientes.put(cliente.getCpf(), cliente);
        } else {
            throw new RuntimeException();
        }

    }

    public Cliente buscarCliente(String cpf) {
        // Retorna o cliente pelo CPF ou null se não encontrado
        for (String key : clientes.keySet()) {
            if (clientes.get(key).getCpf().equals(cpf)) {
                return clientes.get(cpf);
            }
        }
        return null;
    }

    public void adicionarInvestimento(String cpf, Investimento inv) {

        Cliente c = buscarCliente(cpf);
        if (c != null) {
            // Busca o cliente e adiciona o investimento
            c.adicionarInvestimento(inv);
        } else {
            // Tratamento de exceção se cliente não encontrado
            throw new RuntimeException();
        }
    }

    public void listarInvestimentos(String cpf) {
        Cliente c = buscarCliente(cpf);
        if (c != null) {
            // Lista todos os investimentos de um cliente
            System.out.println(c.getInvestimentos().toString());
        } else {
            // Tratamento de exceção se cliente não encontrado
            throw new RuntimeException();
        }
    }

    public void relatorioGeral() {
        // Lista todos os clientes e seus totais investidos
        for (String cpf : clientes.keySet()) {
            System.out.println(clientes.get(cpf).toString());
        }
    }
}
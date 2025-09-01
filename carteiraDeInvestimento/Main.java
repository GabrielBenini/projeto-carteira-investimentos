package br.com.agibank.devsdoagi.hackaton.carteiraDeInvestimento;


import com.sun.nio.sctp.IllegalReceiveException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        boolean rodando = true;

        SistemaInvestimentos sistema = new SistemaInvestimentos();

        while (rodando) {
            System.out.println("\n=== MENU BANCO DIGITAL ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Adicionar Investimento");
            System.out.println("3 - Listar Investimento de um Cliente");
            System.out.println("4 - Relatorio Geral");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao;

            while (true) {
                try {
                    opcao = Integer.parseInt(sc.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println(Style.F_VERMELHA + "Opção inválida!" + Style.RESETAR);
                }
            }

            switch (opcao) {
                case 1:
                    System.out.println(Style.F_VERDE + "Cadastrar Cliente" + Style.RESETAR);
                    cadastrarCliente(sc, sistema);
                    break;
                case 2:
                    System.out.println(Style.F_VERDE + "Adicionar Investimento" + Style.RESETAR);
                    adicionarInvestimento(sc, sistema);
                    break;
                case 3:
                    System.out.println(Style.F_VERDE + "Listar Investimento" + Style.RESETAR);
                    listarInvestimentos(sc, sistema);
                    break;
                case 4:
                    System.out.println(Style.F_VERDE + "Gerar Relatório" + Style.RESETAR);
                    sistema.relatorioGeral();
                    break;
                case 0:
                    rodando = false;
                    break;
                default:
                    System.out.println(Style.F_VERMELHA + "Opção inválida!" + Style.RESETAR);
            }
        }
        sc.close();
    }


    private static void cadastrarCliente(Scanner sc, SistemaInvestimentos sistema) {
        System.out.print("Informe o CPF do cliente: ");
        String cpf = sc.nextLine();

        System.out.print("Informe o nome do cliente: ");
        String nome = sc.nextLine();

        System.out.print("Informe o email do cliente: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente(nome, cpf, email);

        try {
            sistema.cadastrarCliente(cliente);
            System.out.println(Style.F_AZUL + "Cliente cadastrado com sucesso!" + Style.RESETAR);
        } catch (RuntimeException e) {
            System.out.println(Style.F_VERMELHA + "CPF já cadastrado!" + Style.RESETAR);
        }
    }

    private static void adicionarInvestimento(Scanner sc, SistemaInvestimentos sistema) {
        System.out.print("Informe o CPF do cliente: ");
        String cpf = sc.nextLine();

        Cliente cliente = sistema.buscarCliente(cpf);

        if (cliente != null) {
            System.out.print("Informe o tipo de investimento: ");
            String tipo = sc.nextLine();
            Double valor = .0;

            while(true) {
                try {
                    System.out.print("Informe o valor a ser investido: R$ ");
                     valor = sc.nextDouble();
                    if (valor < 0) throw new IllegalReceiveException();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println(Style.F_VERMELHA + "Só são permitidos números." + Style.RESETAR);
                } catch (IllegalReceiveException e) {
                    System.out.println(Style.F_VERMELHA + "Só são permitidos números positivos." + Style.RESETAR);
                } finally {
                    sc.nextLine();
                }
            }

            try {
                sistema.adicionarInvestimento(cpf, new Investimento(tipo, valor));
                System.out.println(Style.F_AZUL + "Investimento realizado com sucesso!" + Style.RESETAR);
            } catch (RuntimeException e) {
                System.out.println(Style.F_VERMELHA + "Cliente não encontrado na base de dados." + Style.RESETAR);
            }
        } else {
            System.out.println(Style.F_VERMELHA + "Cliente não encontrado na base de dados." + Style.RESETAR + "\nFaça o cadastro do clientes antes de fazer um investimento.");
        }
    }

    private static void listarInvestimentos(Scanner sc, SistemaInvestimentos sistema) {
        System.out.print("Informe o CPF do cliente: ");
        String cpf = sc.nextLine();

        Cliente cliente = sistema.buscarCliente(cpf);

        if (cliente != null) {
            System.out.println(cliente.getInvestimentos());
            System.out.println("Total investido= R$ " + cliente.getTotalInvestido());
        } else {
            System.out.println(Style.F_VERMELHA + "Cliente não encontrado na base de dados." + Style.RESETAR + "\nFaça o cadastro do clientes antes de fazer um investimento.");
        }

    }


}





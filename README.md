# 📈 Carteira de Investimentos

Sistema simples de **gestão de clientes e investimentos**, desenvolvido em Java, como parte do **Hackaton - Coleções de Objetos**.  
O sistema roda no console e permite cadastrar clientes, registrar investimentos, listar dados e gerar relatórios de forma prática.

---

## 🚀 Funcionalidades

- **Cadastro de Clientes**
    - Cada cliente possui **CPF (único)**, nome e e-mail.
    - Os clientes são armazenados em um `Map<String, Cliente>`, onde a chave é o CPF.
    - Caso tente cadastrar um CPF já existente, o sistema emite uma mensagem de erro.

- **Adicionar Investimentos**
    - Cada cliente pode registrar vários investimentos com:
        - Tipo (Tesouro Selic, CDB, Ações, etc.)
        - Valor aplicado
    - Inclui **tratamento de exceções**:
        - Valor deve ser numérico e positivo.

- **Listar Investimentos de um Cliente**
    - Consulta por CPF.
    - Exibe todos os investimentos cadastrados e o **total investido**.

- **Relatório Geral**
    - Mostra todos os clientes cadastrados e o total investido por cada um.

---

## 📋 Menu do Sistema

```text
1 - Cadastrar cliente
2 - Adicionar investimento
3 - Listar investimentos de um cliente
4 - Relatório geral
0 - Sair
```


## 🛠️ Tecnologias Utilizadas

Java 17+

Coleções: Map, List e ArrayList

Estruturação orientada a objetos (POO)

Tratamento de exceções

## 📂 Estrutura de Classes

Cliente → Representa o cliente e seus investimentos.

Investimento → Representa cada aplicação financeira.

SistemaInvestimentos → Gerencia clientes e investimentos.

Main → Ponto de entrada do programa com menu interativo.
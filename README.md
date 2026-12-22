# Arruda Bank - O Banco dos Tricolores!

O Banco facilitador dos torcedores do mais querido!

> Projeto de estudo focado em construir o backend de um banco digital do zero com **Java** e **Spring Boot**, sem copiar códigos prontos — com uma leve sátira ao **Santa Cruz Futebol Clube**.

## 🚀 Status do Projeto

Em fase de inicialização (configuração do ambiente, banco de dados e estrutura base).

## 🛠️ Tecnologias

* **Java 21**
* **Spring Boot** (Web, Data JPA, Validation)
* **PostgreSQL** (Supabase)
* **Flyway** (Migrations)
* **Apache Kafka** *(planejado para o fluxo assíncrono do Pix)*
* **Spring Security + JWT** *(planejado)*
* **JUnit & Mockito** *(testes unitários)*

## 📋 Funcionalidades Planejadas

* **Contas & Clientes:** Cadastro, abertura de conta e controle de saldo.
* **Ledger (Extrato):** Registro imutável de transações e lançamentos (débito e crédito).
* **Pix, Depósito e Saque:** Movimentações financeiras (com mensageria via Kafka no Pix).
* **Caixinhas:** Separação de saldo para objetivos com rendimento.
* **Cartão de Crédito:** Categorias temáticas (`ARQUIBANCADA`, `SOCIAIS`, `CADEIRA_CATIVA`), faturas futuras e antecipação de parcelas.
* **Empréstimos:** Simulação de juros compostos (Tabela Price).
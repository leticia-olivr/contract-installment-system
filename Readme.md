# Sistema de Parcelamento de Contratos (Java)

## Sobre o Projeto

Este projeto é uma aplicação em Java desenvolvida com o objetivo de praticar conceitos de Programação Orientada a Objetos (POO).
O sistema simula o processamento de contratos, gerando parcelas com base em um serviço de pagamento online.

A aplicação permite:

* Criar um contrato com número, data e valor total
* Definir a quantidade de parcelas
* Calcular automaticamente as parcelas com juros e taxas
* Exibir os dados das parcelas (data de vencimento e valor)

---

## Tecnologias e Conceitos

* Java
* Programação Orientada a Objetos (POO)
* Encapsulamento
* Interfaces e Polimorfismo
* Injeção de Dependência
* Arquitetura em Camadas (Application, Services, Entities)
* API de Datas do Java (`LocalDate`)
* Coleções (`List`)

---

## Estrutura do Projeto

```
src/
 ├── application/
 │    └── Program.java
 ├── entities/
 │    ├── Contract.java
 │    └── Installment.java
 ├── services/
 │    ├── ContractService.java
 │    ├── OnlinePaymentService.java
 │    └── PaypalService.java
```

---

## Lógica de Negócio

O sistema utiliza uma abstração (`OnlinePaymentService`) para definir as regras de pagamento.

A implementação atual aplica:

* Juros mensais de 1%
* Taxa de pagamento de 2%

As parcelas são geradas automaticamente com base na data do contrato e no número de meses definido pelo usuário.

---

## Como Executar

1. Clone o repositório:

```
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Compile o projeto

3. Execute a classe principal:

```
Program.java
```

4. Insira os dados solicitados no terminal

---

## Observações

Este projeto foi desenvolvido com fins educacionais, com foco no fortalecimento dos conceitos fundamentais de Java e POO.

A arquitetura foi estruturada de forma a permitir futuras extensões, como a adição de novos serviços de pagamento.

---

## Melhorias Futuras

* Implementar novos métodos de pagamento
* Adicionar validação de dados e tratamento de erros
* Desenvolver uma API REST com Spring Boot
* Integrar com banco de dados relacional

---

## Autora

Leticia
Estudante de Sistemas para Internet
Focada em desenvolvimento Back-End com Java

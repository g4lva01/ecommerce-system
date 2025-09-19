# 🧱 Arquitetura de Microsserviços com Spring Boot

Este projeto tem como objetivo desenvolver uma arquitetura de microsserviços em **Java** utilizando o **Spring Boot**, abordando desde a criação e configuração dos serviços até a integração com mensageria e ferramentas de apoio ao desenvolvimento.

## 🚀 Visão Geral

O desafio consiste em construir dois microsserviços principais:

- **Warehouse (Armazém):** Responsável pela gestão de estoque e produtos.
- **Storefront (Vitrine):** Responsável pela exibição dos produtos e interação com o cliente.

Esses serviços se comunicam de duas formas:

- **Síncrona:** via chamadas HTTP REST.
- **Assíncrona:** utilizando **RabbitMQ** como broker de mensagens.

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- RabbitMQ
- Docker (para orquestração local)
- PostgreSQL (como banco de dados)
- OpenAPI / Swagger (documentação de APIs)
- Lombok
- Maven

## 📦 Estrutura dos Microsserviços

```text
microservices-architecture/
├── warehouse-service/
│   ├── src/
│   └── pom.xml
├── storefront-service/
│   ├── src/
│   └── pom.xml
└── docker-compose.yml

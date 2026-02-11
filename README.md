# API de Gerenciamento de Usuários com Spring Data JPA

Este repositório contém uma aplicação backend robusta desenvolvida em Java, focada na implementação prática de persistência de dados e consultas personalizadas. O projeto demonstra a integração eficiente entre o framework Spring Boot e o banco de dados relacional PostgreSQL.

## 💻 Sobre o Projeto

A aplicação foi desenhada para gerenciar o ciclo de vida de registros de usuários (entidade `User`). Utiliza o **Spring Data JPA** para abstrair a camada de dados, permitindo a execução de operações de CRUD e buscas avançadas através de *Query Methods* e consultas personalizadas em JPQL.

### Funcionalidades Técnicas:
* **Mapeamento Objeto-Relacional (ORM)**: Utilização do Hibernate para sincronização automática entre classes Java e tabelas SQL.
* **Camada de Persistência**: Implementação de repositórios que suportam filtros complexos e buscas por fragmentos de nome.
* **Carga de Dados Automatizada**: Componente `CommandLineRunner` configurado para alimentar o banco de dados e validar as consultas durante a inicialização.

## 🛠️ Ferramentas e Tecnologias

* **Linguagem**: Java 21.
* **Framework**: Spring Boot 4.0.2.
* **Banco de Dados**: PostgreSQL.
* **ORM**: Spring Data JPA (Hibernate).
* **Gestão de Dependências**: Maven.
* **IDE**: IntelliJ IDEA.

## ⚙️ Configuração Obrigatória

Para rodar este projeto localmente, é necessário ajustar as configurações de conexão no arquivo `application.properties`.

1. Acesse o caminho: `src/main/resources/application.properties`.
2. Substitua as variáveis abaixo pelas credenciais do seu ambiente local:

```properties
# CONFIGURAÇÃO DO POSTGRESQL

# Substitua 'SEU_TABELA' pelo nome do banco de dados que criou (ex: dio_db)
spring.datasource.url=jdbc:postgresql://localhost:5432/SEU_TABELA

# Substitua 'SUA_SENHA' pela senha do seu usuário 'postgres'
spring.datasource.password=SUA_SENHA

# Outras configurações padrão
spring.datasource.username=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

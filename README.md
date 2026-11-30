# GestãoIoT - LP2

## Sobre o projeto

O GestãoIoT é uma API REST desenvolvida como trabalho prático da disciplina de Linguagem de Programação II do curso de Bacharelado em Ciência da Computação do IFSULDEMINAS - Campus Muzambinho.

O sistema tem como objetivo auxiliar no gerenciamento de sensores, atuadores e componentes eletrônicos utilizados em projetos de Internet das Coisas (IoT).

## Funcionalidades

- Cadastro de equipamentos.
- Listagem de registros com paginação.
- Atualização de informações.
- Exclusão de registros.
- Controle de quantidade em estoque.
- Validação dos dados recebidos.
- Persistência de dados no MySQL.

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Lombok
- Jakarta Validation
- MySQL
- Maven
- Insomnia
- Eclipse IDE
- MySQL Workbench
- Visual Paradigm

## Entidades

O sistema possui três entidades principais:

### Sensor

- ID
- Nome
- Tipo de sensor
- Fabricante
- Unidade de medida
- Quantidade em estoque
- Ativo

### Atuador

- ID
- Nome
- Tipo de atuador
- Fabricante
- Estado atual
- Quantidade em estoque
- Ativo

### Componente

- ID
- Nome
- Tipo
- Fabricante
- Modelo
- Quantidade em estoque

## Endpoints da API

| Método | Endpoint | Operação |
|--------|----------|----------|
| POST | /sensor | Cadastrar sensor |
| GET | /sensor | Listar sensores |
| PUT | /sensor | Atualizar sensor |
| DELETE | /sensor/{id} | Excluir sensor |
| POST | /atuador | Cadastrar atuador |
| GET | /atuador | Listar atuadores |
| PUT | /atuador | Atualizar atuador |
| DELETE | /atuador/{id} | Excluir atuador |
| POST | /componente | Cadastrar componente |
| GET | /componente | Listar componentes |
| PUT | /componente | Atualizar componente |
| DELETE | /componente/{id} | Excluir componente |

## Estrutura do projeto

O projeto segue a estrutura apresentada durante a disciplina, utilizando:

- **Entity:** representação das entidades do banco de dados.
- **Repository:** acesso e manipulação dos registros.
- **Controller:** gerenciamento das requisições HTTP.
- **DTO:** transferência e validação dos dados de cadastro, alteração e listagem.

## Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/lucasm-araujo/GestaoIoT-LP2.git
```

### 2. Criar o banco de dados

```sql
CREATE DATABASE gestao_iot_lp2;
```

### 3. Configurar a conexão

Configure as credenciais do MySQL por meio das variáveis de ambiente DB_USER e DB_PASSWORD, conforme definido no arquivo application.properties.

### 4. Executar a aplicação

Importe o projeto como um projeto Maven no Eclipse e execute a classe GestaoIotApplication.java.

As tabelas serão criadas automaticamente pelo Hibernate.

A API estará disponível em:

```
http://localhost:8081
```

## Diagramas

Os diagramas desenvolvidos para o trabalho estão disponíveis na pasta [diagramas](./diagramas).

- Diagrama Entidade-Relacionamento (DER).
- Diagrama de Classes UML.

## Testes da API

As requisições utilizadas para testar os CRUDs estão disponíveis na pasta [insomnia](./insomnia).

Para realizar os testes, importe o arquivo YAML no Insomnia e execute as requisições com a aplicação em funcionamento.

## Informações acadêmicas

- Instituição: IFSULDEMINAS - Campus Muzambinho
- Curso: Bacharelado em Ciência da Computação
- Disciplina: Linguagem de Programação II
- Ano: 2026

## Autor

Lucas Mendes Araújo

[GitHub](https://github.com/lucasm-araujo)

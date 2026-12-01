O MadOutfits é um projeto de uma loja virtual de roupas desenvolvido em Java com Spring Boot e integrado a um banco de dados MySQL. O objetivo é gerenciar informações de clientes, produtos, categorias, endereços, pedidos e pagamentos. O projeto foi desenvolvido para aplicar conceitos de programação orientada a objetos.

# Integrantes
Arthur Rodrigues Cavalcanti

# MadOutfits — Backend

## Requisitos
- Java 21
- MySQL 8


## Banco de dados
1. Abra o MySQL Workbench.
2. Execute/import o arquivo `madoutfitsbanco.sql` que esta na pasta database (ele cria o schema `madoutfits`).
3. Confira se o schema `madoutfits` existe.

## Configuração
Edite `backend/src/main/resources/application.properties` e informe a senha local do MySQL em `spring.datasource.password`. 

A configuração `spring.jpa.hibernate.ddl-auto=validate` foi mantida para validar o mapeamento sem recriar nem alterar tabelas.

## Executar
Abra a pasta `backend` e execute `BackendApplication`

A API fica em `http://localhost:8080`.


- As validações retornam HTTP 400; recursos inexistentes retornam 404; conflitos de integridade retornam 409.
- O projeto foi preparado para testes locais; a conexão real depende da senha e do MySQL configurados na máquina de quem executar. O arquivo `MadOutfits-Requests.http` contém exemplos de requisições que podem ser executadas pelo cliente HTTP do IntelliJ.

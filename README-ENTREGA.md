O MadOutfits é um projeto de uma loja virtual de roupas desenvolvido em Java com Spring Boot e integrado a um banco de dados MySQL. O objetivo é gerenciar informações de clientes, produtos, categorias, endereços, pedidos e pagamentos. O projeto foi desenvolvido para aplicar conceitos de programação orientada a objetos.



# MadOutfits — Backend

## Requisitos
- Java 21
- MySQL 8
- IntelliJ IDEA ou outra IDE Java

## Banco de dados
1. Abra o MySQL Workbench.
2. Execute/import o arquivo `../Dump20261127.sql` (ele cria o schema `madoutfits`).
3. Confira se o schema `madoutfits` existe.

## Configuração
Edite `backend/src/main/resources/application.properties` e informe a senha local do MySQL em `spring.datasource.password`. Não compartilhe essa senha.

A configuração `spring.jpa.hibernate.ddl-auto=validate` foi mantida para validar o mapeamento sem recriar nem alterar tabelas.

## Executar
Abra a pasta `backend` no IntelliJ e execute `BackendApplication`, ou use `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).

A API fica em `http://localhost:8080`.

## Endpoints
Todos os recursos possuem `POST /recurso`, `GET /recurso`, `GET /recurso/{id}`, `PUT /recurso/{id}` e `DELETE /recurso/{id}`.

| Recurso | Caminho |
|---|---|
| Cliente | `/clientes` |
| Endereço | `/enderecos` |
| Telefone | `/telefones` |
| Categoria | `/categorias` |
| Subcategoria | `/subcategorias` |
| Produto | `/produtos` |
| Tamanho/estoque | `/tamanhos-produto` |
| Pedido | `/pedidos` |
| Item do pedido | `/itens-pedido` |
| Pagamento | `/pagamentos` |

## Conceitos de POO demonstrados
- Encapsulamento: atributos privados e métodos de acesso.
- Herança: `Cliente` herda de `Pessoa`; `Produto` herda de `ItemComerciavel`.
- Abstração: `Pessoa` e `ItemComerciavel` são classes abstratas.
- Interfaces: `CrudService<T>` define um contrato genérico; os dez services o implementam.
- Polimorfismo: cada service implementa (`@Override`) os métodos definidos pelo contrato `CrudService<T>`.

## Observações
- Senha do cliente é aceita na entrada, mas não é incluída nas respostas JSON. Para produção, ainda seria necessário implementar hash seguro de senha e autenticação.
- As validações retornam HTTP 400; recursos inexistentes retornam 404; conflitos de integridade retornam 409.
- O projeto foi preparado para testes locais; a conexão real depende da senha e do MySQL configurados na máquina de quem executar. O arquivo `MadOutfits-Requests.http` contém exemplos de requisições que podem ser executadas pelo cliente HTTP do IntelliJ.

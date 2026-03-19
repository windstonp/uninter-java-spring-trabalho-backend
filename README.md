# API REST - Baozi Store

API REST desenvolvida para gerenciar clientes, produtos e pedidos da Baozi Store, uma pequena loja de pão chinês.

## Tecnologias Utilizadas

- Java 21
- Spring Boot 4.0.3
- Spring Data JPA
- MySQL 8.0
- Docker & Docker Compose
- Gradle

## Estrutura do Projeto

```
src/main/java/br/com/alves/uninter_trabalho_backend/
├── model/              # Entidades JPA
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/         # Repositórios Spring Data
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
├── controller/         # Controllers REST
│   ├── ClienteController.java
│   ├── ProdutoController.java
│   └── PedidoController.java
└── UninterTrabalhoBackendApplication.java
```

## Como Executar

### Pré-requisitos
- Docker instalado
- Docker Compose instalado

### Executar a aplicação

```bash
docker-compose up -d
```

Este comando irá:
1. Criar um container MySQL com volume persistente
2. Construir a imagem da aplicação Spring Boot
3. Iniciar ambos os containers
4. A aplicação estará disponível em: `http://localhost:8080`

### Parar a aplicação

```bash
docker-compose down
```

### Ver logs

```bash
# Logs da aplicação
docker-compose logs -f app

# Logs do MySQL
docker-compose logs -f mysql
```

### Reconstruir a aplicação após mudanças no código

```bash
docker-compose up -d --build
```

## Endpoints da API

### Clientes
- `POST /api/clientes` - Criar cliente
- `GET /api/clientes` - Listar todos os clientes
- `GET /api/clientes/{id}` - Buscar cliente por ID
- `DELETE /api/clientes/{id}` - Deletar cliente
- `PUT /api/clientes/{id}` - Atualizar cliente

### Produtos
- `POST /api/produtos` - Criar produto
- `GET /api/produtos` - Listar todos os produtos
- `GET /api/produtos/{id}` - Buscar produto por ID
- `DELETE /api/produtos/{id}` - Deletar produto
- `PUT /api/produtos/{id}` - Atualizar produto

### Pedidos
- `POST /api/pedidos` - Criar pedido
- `GET /api/pedidos` - Listar todos os pedidos
- `GET /api/pedidos/{id}` - Buscar pedido por ID
- `DELETE /api/pedidos/{id}` - Deletar pedido
- `PUT /api/pedidos/{id}` - Atualizar pedido

## Exemplos de Requisições

### Criar Cliente
```json
POST http://localhost:8080/api/clientes
Content-Type: application/json

{
  "nome": "João Silva123456",
  "clienteDesde": "2026-03-11"
}
```

### Criar Produto
```json
POST http://localhost:8080/api/produtos
Content-Type: application/json

{
  "nome": "Baozi de Carne",
  "preco": 5.50,
  "estoque": true
}
```

### Criar Pedido
```json
POST http://localhost:8080/api/pedidos
Content-Type: application/json

{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5
}
```

## Console MySQL

Para acessar o banco de dados MySQL:

### Via linha de comando:
```bash
docker exec -it baozi-mysql mysql -u baozi_user -pbaozi_password baozistore
```

### Via cliente MySQL (MySQL Workbench, DBeaver, etc):
- Host: `localhost`
- Port: `3306`
- Database: `baozistore`
- Username: `baozi_user`
- Password: `baozi_password`

## Persistência de Dados

Os dados do MySQL são armazenados em um volume Docker chamado `mysql_data`. Isso significa que:
- Os dados não são perdidos quando você para os containers
- Para limpar completamente os dados, use: `docker-compose down -v`

## Documentação Adicional

- [Guia de Testes no Postman](POSTMAN_GUIDE.md)
- [Especificação da API](ESPECIFICACAO_API.md)
- [Diagrama de Caso de Uso](DIAGRAMA_CASO_USO.md)

## Autor

Desenvolvido como trabalho da disciplina de Desenvolvimento Web Back-End - UNINTER

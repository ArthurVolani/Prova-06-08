# Social Network API

Este projeto implementa uma API RESTful simples para uma rede social, utilizando Java, Spring Boot e JPA. A API permite o gerenciamento de usuários, postagens, comentários e curtidas.

## Requisitos

*   Java 11 ou superior
*   Maven
*   MySQL
*   Bruno, Postman ou Insomnia para testar a API

## Configuração do Banco de Dados

1.  Certifique-se de ter um servidor MySQL rodando localmente.
2.  Crie um banco de dados chamado `socialnetwork` (ou o nome que preferir, e atualize no `src/main/resources/application.properties`).
3.  As credenciais do banco de dados estão configuradas no arquivo `src/main/resources/application.properties`:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/socialnetwork
    spring.datasource.username=root
    spring.datasource.password=password
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.format_sql=true
    ```

    **Importante:** Ajuste `spring.datasource.username` e `spring.datasource.password` para as suas credenciais do MySQL.

## Como Rodar a Aplicação

1.  **Clone o repositório** (se ainda não o fez) ou abra a pasta do projeto no seu IDE (VSCode, IntelliJ, Eclipse).
2.  **Navegue até a raiz do projeto** no terminal.
3.  **Compile e execute a aplicação** usando Maven:

    ```bash
    mvn spring-boot:run
    ```

    Aguarde até que a aplicação inicie. Você verá mensagens no console indicando que o Spring Boot está subindo e que a aplicação está rodando na porta 8080 (por padrão).

## Endpoints da API

Com a API rodando, você pode usar uma ferramenta como Bruno, Postman ou Insomnia para testar os seguintes endpoints:

### Usuários

*   `POST /usuarios`: Cadastrar novo usuário
*   `GET /usuarios`: Listar todos os usuários
*   `GET /usuarios/{id}`: Obter detalhes de um usuário
*   `PUT /usuarios/{id}`: Atualizar dados do usuário
*   `DELETE /usuarios/{id}`: Deletar usuário

### Postagens

*   `POST /postagens`: Criar nova postagem (vinculada a um usuário)
*   `GET /postagens`: Listar todas as postagens
*   `GET /postagens/{id}`: Detalhar uma postagem
*   `GET /usuarios/{id}/postagens`: Listar postagens de um usuário

### Comentários

*   `POST /comentarios`: Criar um comentário em uma postagem
*   `GET /postagens/{id}/comentarios`: Listar comentários de uma postagem

### Curtidas

*   `POST /curtidas`: Curtir uma postagem
*   `GET /postagens/{id}/curtidas`: Listar todos os usuários que curtiram uma postagem

## Estrutura do Projeto

```
. 
├── pom.xml
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── socialnetwork
│   │   │           ├── SocialNetworkApiApplication.java
│   │   │           ├── controllers
│   │   │           │   ├── CommentController.java
│   │   │           │   ├── LikeController.java
│   │   │           │   ├── PostController.java
│   │   │           │   └── UserController.java
│   │   │           ├── dtos
│   │   │           │   ├── CommentDTO.java
│   │   │           │   ├── LikeDTO.java
│   │   │           │   ├── PostDTO.java
│   │   │           │   └── UserDTO.java
│   │   │           ├── entities
│   │   │           │   ├── Comment.java
│   │   │           │   ├── Like.java
│   │   │           │   ├── Post.java
│   │   │           │   └── User.java
│   │   │           ├── repositories
│   │   │           │   ├── CommentRepository.java
│   │   │           │   ├── LikeRepository.java
│   │   │           │   ├── PostRepository.java
│   │   │           │   └── UserRepository.java
│   │   │           └── services
│   │   │               ├── CommentService.java
│   │   │               ├── LikeService.java
│   │   │               ├── PostService.java
│   │   │               └── UserService.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── socialnetwork
│                   └── SocialNetworkApiApplicationTests.java
└── .gitignore
```



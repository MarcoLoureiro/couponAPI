# Regras de Negócio

<strong> Create </strong>

Um cupom pode ser cadastrado a qualquer momento e possui como obrigatórios os campos:
- code
- description
- discountValue
- expirationDate
- O código de um cupom é um campo alfanumérico com um tamanho padrão de 6 caracteres.
- Caracteres especiais podem ser aceitos na criação, contudo precisam ser removidos pela aplicação antes de salvar e retornar na resposta, garantindo o tamanho de 6 caracteres.
- O valor de desconto do cupom possui um saldo mínimo de 0,5 sem máximo predeterminado.
- O cupom nunca pode ser criado com data de expiração no passado.
- Um cupom pode ser criado como já publicado.

<strong> Delete</strong>

- Um cupom pode ser deletado a qualquer momento.
- Deve ser feito um soft delete do cupom no banco de dados, garantindo a não perda de informações recebidas no cadastro.
- Não deve ser possível deletar um cupom já deletado.



# Requisitos

- Testes cobrindo as regras de negócio (80%).
- Utilização de banco em memória H2.
- Publicação do projeto no GitHub com repositório público.
- As regras de negócio devem estar encapsuladas em objetos de domínio.
- Docker e Docker Compose.
- Swagger.

# Tecnologias
- Docker
- Spring Boot
- Java 17
- Banco de dados H2
- Swagger

# Instruções para execução via docker
- No diretório do projeto: docker-compose up -d --build (execução com a imagem já gerada)
- Caso de nova imagem (mvn clean package) e executar o comando acima


# Observações
- Banco h2 acessível por meio do link: localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:coupondb, User Name:sa, Password:)
- A documentação da API com swagger acessível por meio do link
http://localhost:8080/swagger-ui/index.html

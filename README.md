# EmailNotify

## Sobre o projeto

O EmailNotify é uma aplicação back-end baseada em microsserviços que automatiza o envio de e-mails de boas-vindas após o cadastro de usuários.

O projeto foi desenvolvido com o objetivo de aplicar conceitos de microsserviços, mensageria e comunicação assíncrona utilizando Java, Spring Boot e RabbitMQ.

A aplicação é dividida em dois serviços independentes, cada um com suas próprias responsabilidades e banco de dados.

## Funcionalidades

- Cadastro e listagem de usuários via API REST.
- Validação dos dados de cadastro.
- Prevenção de cadastros com e-mails duplicados.
- Publicação e consumo de mensagens com RabbitMQ.
- Envio automático de e-mails de boas-vindas via SMTP.
- Registro do histórico de notificações.
- Controle do status de envio dos e-mails.
- Tratamento de exceções.
- Versionamento dos bancos de dados com Flyway.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem de programação |
| Spring Boot | Desenvolvimento dos microsserviços |
| Spring Web MVC | API REST |
| Spring Data JPA / Hibernate | Persistência de dados |
| Spring AMQP | Integração com RabbitMQ |
| RabbitMQ / CloudAMQP | Mensageria assíncrona |
| Spring Mail | Envio de e-mails via SMTP |
| PostgreSQL | Bancos de dados relacionais |
| Flyway | Versionamento dos bancos de dados |
| MapStruct | Mapeamento de objetos |
| Bean Validation | Validação de dados |
| Lombok | Redução de código repetitivo |
| Docker Compose | Infraestrutura local |
| Maven | Gerenciamento de dependências |

## Arquitetura

O projeto utiliza uma arquitetura de microsserviços, com comunicação assíncrona através do RabbitMQ.

```mermaid
flowchart TD
    A[Cliente] -->|HTTP REST| B

    subgraph U[MS-USUARIO]
        B[UsuarioController] --> C[UsuarioService]
        C --> D[(PostgreSQL - Usuarios)]
        C --> E[EmailProducer]
    end

    E -->|Publicacao| F[RabbitMQ]
    F -->|Consumo| G

    subgraph M[MS-EMAIL]
        G[EmailConsumer] --> H[EmailService]
        H --> I[(PostgreSQL - Emails)]
    end

    H --> J[Servidor SMTP]
    J --> K[Destinatario]
```

### Responsabilidades dos microsserviços

| Microsserviço | Responsabilidade |
|---|---|
| ms-usuario | Gerenciar usuários e publicar mensagens de notificação |
| ms-email | Consumir mensagens, enviar e-mails e registrar o resultado |

### Fluxo de comunicação

1. O cliente realiza uma requisição de cadastro.
2. O microsserviço de usuários valida e persiste os dados.
3. O Producer publica uma mensagem no RabbitMQ.
4. O Consumer recebe a mensagem.
5. O microsserviço de e-mail realiza o envio via SMTP.
6. O resultado do envio é registrado no banco de dados.

## Estrutura do projeto

```text
EmailNotify/
├── ms-usuario/
│   ├── src/
│   └── pom.xml
├── ms-email/
│   ├── src/
│   └── pom.xml
├── .env.example
├── .gitignore
├── docker-compose.yaml
└── README.md
```

## Diferenciais técnicos

### Comunicação assíncrona

O cadastro de usuários e o envio de e-mails são realizados por serviços independentes.

A comunicação ocorre através do RabbitMQ, permitindo que o serviço de usuários não precise aguardar a conclusão do envio de e-mail.

### Producer e Consumer

O microsserviço de usuários atua como Producer, publicando mensagens em uma fila do RabbitMQ.

O microsserviço de e-mail atua como Consumer, utilizando RabbitListener para receber e processar as mensagens.

As mensagens são serializadas em JSON.

### Banco de dados por serviço

Cada microsserviço possui seu próprio banco PostgreSQL, mantendo a persistência de dados independente.

### Controle de envio

O resultado do envio de cada e-mail é registrado no banco de dados com um dos seguintes status:

- ENVIADO
- FALHOU

### Integração SMTP

O envio de e-mails é realizado através do Spring Mail, utilizando SMTP com autenticação e STARTTLS.

## Endpoints

### MS-USUARIO — Porta 8081

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/usuarios/cadastrar` | Cadastrar usuário |
| GET | `/api/usuarios` | Listar usuários cadastrados |

Exemplo de requisição:

```json
{
  "nome": "Usuario Teste",
  "email": "usuario@example.com"
}
```

Para testar o recebimento, utilize um endereço de e-mail ao qual você tenha acesso.

O microsserviço de e-mail realiza o processamento através do RabbitMQ, sem necessidade de um endpoint REST para envio.

## Como executar

### Pré-requisitos

- Java 17
- Docker e Docker Compose
- Git
- Instância RabbitMQ
- Conta SMTP configurada

Os microsserviços utilizam Maven Wrapper.

### 1. Clonar o repositório

```bash
git clone https://github.com/FelipeBernall/EmailNotify.git
cd EmailNotify
```

### 2. Configurar as variáveis de ambiente

```bash
cp .env.example .env
```

Preencha as variáveis dos bancos PostgreSQL, RabbitMQ e SMTP.

| Variável | Descrição |
|---|---|
| USUARIO_DB_NAME | Banco de dados de usuários |
| USUARIO_DB_USER | Usuário do banco |
| USUARIO_DB_PASSWORD | Senha do banco |
| USUARIO_DB_PORT | Porta local do banco |
| EMAIL_DB_NAME | Banco de dados de e-mails |
| EMAIL_DB_USER | Usuário do banco |
| EMAIL_DB_PASSWORD | Senha do banco |
| EMAIL_DB_PORT | Porta local do banco |
| RABBITMQ_URL | URL de conexão com o RabbitMQ |
| RABBITMQ_QUEUE | Nome da fila |
| EMAIL_USERNAME | Conta utilizada para envio SMTP |
| EMAIL_PASSWORD | Credencial de autenticação SMTP |

Utilize portas diferentes e disponíveis para os dois bancos.

A aplicação utiliza o servidor SMTP do Gmail. Configure uma senha de aplicativo quando aplicável.

O arquivo .env não deve ser versionado.

### 3. Iniciar os bancos de dados

```bash
docker compose up -d
```

### 4. Executar o MS-EMAIL

Em um terminal, a partir da raiz do projeto:

```bash
set -a
source .env
set +a

cd ms-email
./mvnw spring-boot:run
```

### 5. Executar o MS-USUARIO

Em outro terminal, a partir da raiz do projeto:

```bash
set -a
source .env
set +a

cd ms-usuario
./mvnw spring-boot:run
```

Os serviços estarão configurados nas seguintes portas:

- MS-EMAIL: 8080
- MS-USUARIO: 8081

### 6. Testar a aplicação

Realize o cadastro de um usuário através do endpoint:

POST http://localhost:8081/api/usuarios/cadastrar

Confira o recebimento do e-mail, os logs dos microsserviços e o registro do envio no banco de dados.

## Escopo do projeto

O projeto possui finalidade educacional, com foco no aprendizado de microsserviços e comunicação assíncrona.

Não implementa mecanismos adicionais de garantia de entrega ponta a ponta, como Transactional Outbox ou idempotência.

O status ENVIADO representa o sucesso da operação SMTP, não a confirmação de leitura ou entrega na caixa de entrada.

## Créditos

Projeto desenvolvido a partir dos estudos de microsserviços e RabbitMQ no curso Java10x, com adaptações na organização e implementação do código.

## Autor

**Felipe Bernal**

[GitHub](https://github.com/FelipeBernall)
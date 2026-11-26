# 🔗 API de Empréstimos de Equipamentos

API REST backend desenvolvida com Java e Spring Boot para controlar empréstimos de equipamentos corporativos, com autenticação, autorização, regras de negócio, persistência de dados e documentação interativa.

Este projeto demonstra práticas de engenharia backend aplicadas a um problema real: controlar quais equipamentos estão disponíveis, quem está utilizando cada item e quando ele deve ser devolvido.

## 🎯 Problema resolvido

Empresas precisam controlar notebooks, monitores e outros equipamentos corporativos, evitando:

- empréstimos duplicados;
- perda de rastreabilidade dos patrimônios;
- empréstimos para colaboradores com pendências;
- falta de controle sobre prazos de devolução;
- acesso indevido a operações administrativas.

A API utiliza endpoints REST, modelagem de dados, validação, autenticação JWT, autorização por perfil, persistência com Spring Data JPA e regras transacionais de empréstimo e devolução.

## 💼 Valor para o negócio

A solução pode ser aplicada em departamentos de tecnologia, setores de patrimônio, empresas com trabalho híbrido ou remoto e sistemas internos de gestão de ativos.

O principal valor é oferecer rastreabilidade sobre os equipamentos, reduzir conflitos de disponibilidade e centralizar regras que poderiam ser controladas manualmente em planilhas.

## 🚀 Funcionalidades

### 🔐 Autenticação e usuários

- Cadastro de colaboradores.
- Login com e-mail e senha.
- Senhas protegidas com BCrypt.
- Geração de tokens JWT e autenticação por Bearer Token.
- Perfis ADMIN e EMPLOYEE.
- Cadastro público limitado ao perfil EMPLOYEE.
- Acesso administrativo protegido.

### 💻 Controle de equipamentos

- Cadastro de equipamentos.
- Validação de patrimônio duplicado.
- Consulta de disponibilidade.
- Status AVAILABLE, LOANED e INACTIVE.
- Exclusão administrativa.
- Atualização automática do status durante empréstimos e devoluções.

### 📦 Controle de empréstimos

- Empréstimo somente de equipamento disponível.
- Prazo padrão de 14 dias.
- Consulta dos empréstimos do colaborador autenticado.
- Devolução do equipamento.
- Bloqueio de novo empréstimo para colaborador com pendência vencida.
- Validação de propriedade durante a devolução.

### ⚠️ Tratamento de erros

O projeto possui tratamento global com @RestControllerAdvice:

- 400 Bad Request: dados inválidos.
- 401 Unauthorized: usuário não autenticado.
- 403 Forbidden: usuário sem permissão.
- 404 Not Found: recurso inexistente.
- 409 Conflict: duplicidade ou conflito de regra de negócio.

## 🏗️ Estrutura do projeto

~~~text
emprestimos-equipamentos-api/
├── .github/workflows/ci.yml
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/br.com.emprestimos.equipamentos/
    │   │   ├── EquipmentLoanApplication.java
    │   │   ├── config/
    │   │   ├── domain/
    │   │   ├── exception/
    │   │   ├── repository/
    │   │   ├── security/
    │   │   ├── service/
    │   │   └── web/
    │   └── resources/application.yml
    └── test/java/
        ├── ApiIntegrationTest.java
        └── service/
            ├── UserServiceTest.java
            ├── EquipmentServiceTest.java
            └── LoanServiceTest.java
~~~

## ⚙️ Stack utilizada

- Java 17 e Spring Boot 3.
- Spring Web, Spring Data JPA e Spring Security.
- JWT e BCrypt.
- H2 para desenvolvimento local.
- PostgreSQL para configuração de produção.
- Swagger/OpenAPI 3.
- JUnit 5, Mockito e MockMvc.
- Maven, Docker e GitHub Actions.

## ▶️ Como executar

~~~powershell
cd "C:\Users\yagod\OneDrive\Desktop\emprestimos-equipamentos-api"
java -version
mvn clean test
mvn spring-boot:run
~~~

Caso o Maven não esteja no PATH:

~~~powershell
& "$env:USERPROFILE\Tools\apache-maven-3.10.2\bin\mvn.cmd" spring-boot:run
~~~

A API estará disponível em http://localhost:8080.

Documentação Swagger: http://localhost:8080/swagger-ui.html.

## 🔑 Usuário administrativo local

~~~text
E-mail: admin@empresa.com
Senha: admin123
~~~

Essa senha deve ser alterada antes de qualquer uso real.

## 🔄 Fluxo principal

~~~text
Cliente
   ↓
Requisição HTTP
   ↓
Controller REST
   ↓
Validação
   ↓
Autenticação e autorização
   ↓
Service com regras de negócio
   ↓
Repository / Banco de dados
   ↓
Resposta HTTP
~~~

Fluxo de empréstimo:

~~~text
Colaborador autenticado
   ↓
Validação de disponibilidade e pendências
   ↓
Criação do empréstimo
   ↓
Prazo de 14 dias
   ↓
Equipamento marcado como LOANED
~~~

## 🔐 Segurança

O projeto utiliza autenticação stateless, JWT assinado com HMAC, Bearer Token, BCrypt, autorização por perfil, proteção de rotas administrativas e validação de propriedade do empréstimo.

Variáveis importantes:

~~~text
JWT_SECRET
JWT_EXPIRATION_MINUTES
DATABASE_URL
DATABASE_USERNAME
DATABASE_PASSWORD
DATABASE_DRIVER
~~~

## 🧪 Testes automatizados

O projeto possui 20 testes:

- 6 testes de usuário.
- 5 testes de equipamentos.
- 5 testes de empréstimos.
- 4 testes de integração com Spring Boot e MockMvc.

~~~powershell
mvn clean test
~~~

## 🐳 Docker

~~~powershell
mvn clean package -DskipTests
docker compose up --build
docker compose down
~~~

## 🔄 Integração contínua

O workflow do GitHub Actions configura o Java 17, utiliza cache do Maven e executa os testes automatizados.

Arquivo: .github/workflows/ci.yml

## 🧠 O que este projeto demonstra

Desenvolvimento de APIs REST, Java e Spring Boot, arquitetura em camadas, autenticação, autorização, JWT, BCrypt, modelagem relacional, regras transacionais, validação, tratamento global de exceções, testes automatizados, OpenAPI, Docker e integração contínua.

## 📈 Possibilidades de evolução

- PostgreSQL como banco principal.
- Migrations com Flyway ou Liquibase.
- Histórico e auditoria de movimentações.
- Notificações de vencimento.
- Paginação, filtros e renovação.
- Recuperação de senha e rotação de chaves JWT.
- Logs estruturados, observabilidade e rate limiting.
- Deploy em cloud, cache, filas e processamento assíncrono.

## 🎯 Objetivo do projeto

Demonstrar como uma API backend pode apoiar um processo corporativo real, conectando:

~~~text
autenticar → validar → aplicar regras de negócio → persistir → controlar disponibilidade → responder
~~~

A proposta é mostrar uma aplicação organizada, testável e preparada para evoluir para uma solução de gestão de ativos corporativos.


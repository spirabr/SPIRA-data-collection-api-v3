### Spira Backend

## 🚀 Começando

Essas instruções permitirão que você obtenha uma cópia do projeto em operação na sua máquina local para fins de desenvolvimento e teste.

Consulte **Implantação** para saber como implantar o projeto.

### 📋 Pré-requisitos


- Java 21
- Maven 3.6+
- Banco de dados PostgreSQL

### 🔧 Instalação


1. Clone o repositório:
   ```sh
   git clone https://git.monitoralabs.com/usp-fapesp/backend.git
   cd spira-backend
   ```

2. Instale as dependências:
   ```sh
   mvn clean install
   ```

### 🏗️ Build

Passos para o build da aplicação local

1. Execute o comando de build:
   ```sh
   mvn package
   ```

### 🚀 Deploy

Descreva os passos para o deploy da aplicação local

1. Configure o banco de dados PostgreSQL no arquivo `application.properties`.

2. Execute a aplicação:
   ```sh
   mvn spring-boot:run
   ```

3. Acesse a API em `http://localhost:8080`.

4. Documentação das requisições em `http://localhost:8080/swagger-ui/index.html`.

## ⚙️ Executando os testes

Explicar como executar os testes automatizados para este sistema.

1. Execute os testes:
   ```sh
   mvn test
   ```

## 📦 Desenvolvimento

Adicione notas adicionais sobre como implantar isso em produção;

## 🛠️ Construído com

* [Spring Boot](https://spring.io/projects/spring-boot) - O framework web usado
* [Maven](https://maven.apache.org/) - Gerente de Dependência
* [PostgreSQL](https://www.postgresql.org/) - Banco de dados

## 🖇️ Colaborando

* **Lucas Trigueiro** - *Backend* - [Dev](https://git.monitoralabs.com/lucas.trigueiro)

## 📌 Versão

Nós usamos [GitLab](https://git.monitoralabs.com/) para controle de versão. Para mais detalhes sobre o versionamento veja o [git flow padrão](https://monitoratecnologia.atlassian.net/wiki/spaces/KBM/pages/3164340283/Git+flow+padr+o).

## ✒️ Autores

* **Lucas Trigueiro** - *Setup inicial do Backend* - [Dev](https://git.monitoralabs.com/lucas.trigueiro)

### 🆕 Ultima revisão em 30/07/2024
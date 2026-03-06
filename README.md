# Sistema de Cadastro de Estudantes

## Descrição

API REST simples desenvolvida em Spring Boot para gerenciamento de informações básicas de estudantes e cursos. O sistema permite consultar informações através de endpoints HTTP, fornecendo dados sobre o sistema, cursos disponíveis e informações de estudantes cadastrados.

## Estrutura do Projeto

O projeto segue as convenções de nomenclatura Java e está organizado da seguinte forma:

```
src/main/java/com/example/sistema_de_cadastro/
├── controller/          # Controladores REST
├── service/             # Lógica de negócio
├── model/               # Modelos de dados
└── dto/                 # Data Transfer Objects
```

## Endpoints Disponíveis

### 1. Informações do Sistema
- **Rota:** `GET /api/sistema/info`
- **Descrição:** Retorna informações sobre o sistema (nome, versão, data/hora atual e status)
- **Resposta:** JSON com informações do sistema
- **Exemplo de uso:**
  ```
  GET http://localhost:8080/api/sistema/info
  ```

### 2. Listar Cursos Disponíveis
- **Rota:** `GET /api/cursos`
- **Descrição:** Retorna uma lista com todos os cursos disponíveis
- **Resposta:** JSON array com nomes dos cursos
- **Exemplo de uso:**
  ```
  GET http://localhost:8080/api/cursos
  ```

### 3. Buscar Curso por ID
- **Rota:** `GET /api/cursos/{id}`
- **Descrição:** Retorna o nome do curso correspondente ao ID fornecido
- **Parâmetros:** `id` (path variable) - ID do curso (1 a 5)
- **Resposta:** String com o nome do curso
- **Exemplo de uso:**
  ```
  GET http://localhost:8080/api/cursos/1
  GET http://localhost:8080/api/cursos/2
  GET http://localhost:8080/api/cursos/3
  ```

### 4. Informações de Estudante por Matrícula
- **Rota:** `GET /api/estudantes/{matricula}`
- **Descrição:** Retorna informações completas do estudante (matrícula, nome, curso, semestre e situação)
- **Parâmetros:** `matricula` (path variable) - Matrícula do estudante
- **Resposta:** JSON com informações do estudante
- **Exemplo de uso:**
  ```
  GET http://localhost:8080/api/estudantes/2024001
  GET http://localhost:8080/api/estudantes/2024002
  GET http://localhost:8080/api/estudantes/2024003
  ```

### 5. Buscar Estudantes por Curso (Endpoint Criativo)
- **Rota:** `GET /api/estudantes/por-curso?curso={nomeCurso}`
- **Descrição:** Retorna uma lista de todos os estudantes matriculados em um curso específico
- **Parâmetros:** `curso` (query parameter) - Nome do curso
- **Resposta:** JSON array com informações dos estudantes
- **Exemplo de uso:**
  ```
  GET http://localhost:8080/api/estudantes/por-curso?curso=Engenharia de Software
  GET http://localhost:8080/api/estudantes/por-curso?curso=Ciência da Computação
  GET http://localhost:8080/api/estudantes/por-curso?curso=Sistemas de Informação
  ```

## Como Executar o Projeto

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Passos para Execução

1. **Clone ou navegue até o diretório do projeto:**
   ```bash
   cd sistema_de_cadastro
   ```

2. **Compile o projeto:**
   ```bash
   ./mvnw clean install
   ```
   ou no Windows:
   ```bash
   mvnw.cmd clean install
   ```

3. **Execute a aplicação:**
   ```bash
   ./mvnw spring-boot:run
   ```
   ou no Windows:
   ```bash
   mvnw.cmd spring-boot:run
   ```

4. **A aplicação estará disponível em:**
   ```
   http://localhost:8080
   ```

## Exemplos de Teste

### Testando com cURL

```bash
# Informações do Sistema
curl http://localhost:8080/api/sistema/info

# Listar Cursos
curl http://localhost:8080/api/cursos

# Buscar Curso por ID
curl http://localhost:8080/api/cursos/1
curl http://localhost:8080/api/cursos/2

# Buscar Estudante por Matrícula
curl http://localhost:8080/api/estudantes/2024001
curl http://localhost:8080/api/estudantes/2024002

# Buscar Estudantes por Curso
curl "http://localhost:8080/api/estudantes/por-curso?curso=Engenharia%20de%20Software"
curl "http://localhost:8080/api/estudantes/por-curso?curso=Ciência%20da%20Computação"
```

### Testando no Navegador

Basta acessar as URLs diretamente no navegador:
- http://localhost:8080/api/sistema/info
- http://localhost:8080/api/cursos
- http://localhost:8080/api/cursos/1
- http://localhost:8080/api/estudantes/2024001
- http://localhost:8080/api/estudantes/por-curso?curso=Engenharia%20de%20Software

## Dados Cadastrados

### Cursos Disponíveis
1. Engenharia de Software
2. Ciência da Computação
3. Sistemas de Informação
4. Análise e Desenvolvimento de Sistemas
5. Engenharia da Computação

### Estudantes Cadastrados
- **Matrícula:** 2024001
  - Nome: João Silva
  - Curso: Engenharia de Software
  - Semestre: 3
  - Situação: ativo

- **Matrícula:** 2024002
  - Nome: Maria Santos
  - Curso: Ciência da Computação
  - Semestre: 5
  - Situação: ativo

- **Matrícula:** 2024003
  - Nome: Pedro Oliveira
  - Curso: Sistemas de Informação
  - Semestre: 2
  - Situação: trancado

## Tecnologias Utilizadas

- **Spring Boot 4.0.3**
- **Java 17**
- **Maven**
- **Spring Web MVC**

## Observações

- Os dados estão "hardcoded" (fixos no código) conforme solicitado
- Não há banco de dados configurado nesta versão
- Todos os endpoints retornam JSON
- A aplicação utiliza injeção de dependência do Spring Framework
- O código segue princípios de Clean Code e boas práticas de arquitetura

## Autor

**Nome:** [Seu Nome]  
**Matrícula:** [Sua Matrícula]

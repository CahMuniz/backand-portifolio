# Back-end — Portfólio Ana Carolina (Java + Spring Boot + MySQL)

API REST que fornece o CRUD de **Comentários** e **Projetos** do portfólio,
persistindo os dados em um banco **MySQL**.

## 🧱 Arquitetura em camadas

```
Controller  (recebe requisições HTTP, valida entrada)
    ↓
Service     (regras de negócio)
    ↓
Repository  (acesso ao banco, via Spring Data JPA)
    ↓
MySQL       (armazenamento persistente)
```

## ▶️ Como rodar no VSCode

1. Instale as extensões **"Extension Pack for Java"** e **"Spring Boot Extension Pack"** no VSCode.
2. Instale o **MySQL** na sua máquina (ou use um container Docker) e crie o banco rodando o script `src/main/resources/banco-de-dados.sql` — ou simplesmente deixe o Hibernate criar as tabelas automaticamente na primeira execução.
3. Defina as variáveis de ambiente (não edite senhas direto no `application.properties`):

   **No terminal integrado do VSCode (Linux/Mac):**
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/portfolio_ana?useSSL=false&serverTimezone=UTC"
   export DB_USUARIO="root"
   export DB_SENHA="sua_senha_aqui"
   export FRONTEND_URL="http://localhost:5500"
   ```

   **No terminal integrado do VSCode (Windows / PowerShell):**
   ```powershell
   $env:DB_URL="jdbc:mysql://localhost:3306/portfolio_ana?useSSL=false&serverTimezone=UTC"
   $env:DB_USUARIO="root"
   $env:DB_SENHA="sua_senha_aqui"
   $env:FRONTEND_URL="http://localhost:5500"
   ```

4. Abra a pasta `backend` no VSCode, abra `PortfolioApplication.java` e clique em **Run** (ou rode `mvn spring-boot:run` no terminal).
5. A API sobe em `http://localhost:8080`. Teste no navegador ou no Postman: `http://localhost:8080/api/comentarios`.

## 🔌 Endpoints disponíveis

| Método | Rota                     | O que faz                  |
|--------|---------------------------|-----------------------------|
| GET    | `/api/comentarios`        | Lista todos os comentários |
| GET    | `/api/comentarios/{id}`   | Busca um comentário         |
| POST   | `/api/comentarios`        | Cria um comentário          |
| PUT    | `/api/comentarios/{id}`   | Edita um comentário         |
| DELETE | `/api/comentarios/{id}`   | Apaga um comentário         |
| GET/POST/PUT/DELETE | `/api/projetos` (e `/{id}`) | Mesmo CRUD, para projetos |

## ☁️ Publicando o back-end (resiliência da arquitetura)

A **Vercel não executa aplicações Java de longa duração** — ela é otimizada para
sites estáticos e funções serverless em outras linguagens. Por isso, a arquitetura
deste projeto é **desacoplada**:

- **Front-end** (HTML/CSS/JS) → Vercel, via GitHub (deploy automático a cada push).
- **Back-end** (Java/Spring Boot) → um provedor que execute Java, por exemplo:
  - [Render](https://render.com) (tem plano gratuito para serviços Java)
  - [Railway](https://railway.app)
  - Uma VM (AWS EC2, Azure, Google Cloud) com o `.jar` executável

Depois de publicar, copie a URL pública do back-end e cole na constante
`API_BASE_URL` do arquivo `frontend/js/script.js`. Enquanto isso não for feito,
o site continua 100% funcional usando armazenamento local no navegador — essa
é a parte "resiliente" da arquitetura: a ausência do back-end não quebra a
experiência da pessoa visitante.

## 🔒 Segurança aplicada neste back-end

- **Prevenção de SQL Injection:** o Spring Data JPA/Hibernate usa consultas
  parametrizadas internamente — nunca concatenamos texto vindo do usuário
  direto em comandos SQL.
- **Validação de entrada:** anotações `@NotBlank` e `@Size` rejeitam dados
  vazios ou maiores que o esperado antes de chegarem ao banco.
- **CORS controlado:** apenas o domínio configurado em `FRONTEND_URL` pode
  chamar a API (em vez de liberar para qualquer origem).
- **Tratamento global de erros:** respostas de erro nunca expõem detalhes
  internos do servidor (`GlobalExceptionHandler`).
- **Credenciais fora do código:** usuário/senha do banco vêm de variáveis de
  ambiente, nunca ficam expostas no repositório do GitHub.

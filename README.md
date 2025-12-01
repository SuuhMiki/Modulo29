# Projeto VendasDB - SQLite

**Autor:** Suelen  
**Data:** 01/12/2025

## Descrição

Projeto Java com Maven para gerenciamento de clientes utilizando SQLite. Implementa o padrão DAO (Data Access Object) para operações CRUD.

**Diferenças do projeto original:**

- ✅ Usa SQLite ao invés de PostgreSQL
- ✅ Não precisa instalar servidor de banco de dados
- ✅ Banco de dados em arquivo local (vendasdb.db)
- ✅ Configuração automática da tabela

## Tecnologias Utilizadas

- Java 21
- Maven
- SQLite JDBC 3.47.1.0
- JUnit 4.13.1

## Estrutura do Projeto

```
src/
├── main/java/br/com/suelen/
│   ├── Main.java
│   ├── domain/
│   │   └── Cliente.java
│   └── dao/generic/jdbc/
│       ├── ConnectionFactory.java
│       └── dao/
│           ├── IClienteDAO.java
│           └── ClienteDAO.java
└── test/java/br/com/suelen/
    ├── ClienteTest.java
    └── TesteConexao.java
```

## Pré-requisitos

### 1. Java

- JDK 21 ou superior

### 2. Maven (opcional)

- Maven 3.6+ instalado

## Vantagens do SQLite

✅ **Sem instalação de servidor** - Banco de dados em arquivo
✅ **Portátil** - Copie o arquivo .db para mover o banco
✅ **Leve** - Ideal para desenvolvimento e aplicações pequenas
✅ **Configuração zero** - Tabelas criadas automaticamente

## Como Executar

### Opção 1: Usando PowerShell (SEM Maven)

#### 1. Executar script de teste automatizado

```powershell
.\executar-teste-sqlite.ps1
```

Este script irá:

- Baixar o driver SQLite JDBC automaticamente
- Compilar todo o código
- Criar o banco de dados e tabelas automaticamente
- Executar os testes de conexão e CRUD

#### 2. Ou compilar manualmente

```powershell
# Criar diretório bin
New-Item -ItemType Directory -Force -Path "bin"

# Baixar driver SQLite (se necessário)
Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.47.1.0/sqlite-jdbc-3.47.1.0.jar" -OutFile "lib\sqlite-jdbc-3.47.1.0.jar"

# Compilar código principal
javac -d bin -cp "lib\*" (Get-ChildItem -Path src\main\java -Filter *.java -Recurse).FullName

# Compilar testes
javac -d bin -cp "bin;lib\*" src\test\java\br\com\suelen\TesteConexao.java

# Executar teste
java -cp "bin;lib\*" br.com.suelen.TesteConexao
```

### Opção 2: Com Maven

#### 1. Compilar o projeto

```bash
mvn clean compile
```

#### 2. Executar os testes JUnit

```bash
mvn test
```

#### 3. Executar a aplicação

```bash
mvn exec:java -Dexec.mainClass="br.com.suelen.Main"
```

## Funcionalidades

### CRUD de Clientes

- **Cadastrar**: Adicionar novo cliente
- **Buscar**: Buscar cliente por código
- **Buscar Todos**: Listar todos os clientes
- **Atualizar**: Atualizar dados do cliente
- **Excluir**: Remover cliente do banco

### Exemplo de Uso

```java
IClienteDAO clienteDAO = new ClienteDAO();

// Criar cliente
Cliente cliente = new Cliente();
cliente.setCodigo("01");
cliente.setNome("Suelen");
clienteDAO.cadastrar(cliente);

// Buscar cliente
Cliente clienteBD = clienteDAO.buscar("01");

// Atualizar cliente
clienteBD.setNome("Suelen Silva");
clienteDAO.atualizar(clienteBD);

// Excluir cliente
clienteDAO.excluir(clienteBD);
```

## Testes Unitários

O projeto possui testes completos para todas as operações CRUD:

- `deveCadastrarBDTest()` - Testa cadastro e exclusão
- `deveBuscarClienteTest()` - Testa busca por código
- `deveExcluirClienteTest()` - Testa exclusão
- `deveRetornarTodosTest()` - Testa listagem completa
- `deveAtualizarClienteTest()` - Testa atualização

## Estrutura do Banco de Dados

### Arquivo: vendasdb.db (criado automaticamente)

### Tabela: tb_cliente

| Coluna | Tipo    | Restrições                |
| ------ | ------- | ------------------------- |
| id     | INTEGER | PRIMARY KEY AUTOINCREMENT |
| codigo | TEXT    | NOT NULL, UNIQUE          |
| nome   | TEXT    | NOT NULL                  |

## Localização do Banco de Dados

O arquivo `vendasdb.db` é criado automaticamente no diretório raiz do projeto na primeira execução.

## Backup do Banco de Dados

Para fazer backup, simplesmente copie o arquivo `vendasdb.db`:

```powershell
Copy-Item vendasdb.db vendasdb-backup.db
```

## Visualizar o Banco de Dados

Você pode usar ferramentas como:

- **DB Browser for SQLite** (https://sqlitebrowser.org/)
- **DBeaver** (https://dbeaver.io/)
- Linha de comando: `sqlite3 vendasdb.db`

## Diferenças do PostgreSQL

| Característica | PostgreSQL              | SQLite                       |
| -------------- | ----------------------- | ---------------------------- |
| Instalação     | Servidor necessário     | Sem instalação               |
| Configuração   | Usuario/senha           | Nenhuma                      |
| Arquivo        | Cliente/servidor        | Arquivo único                |
| Uso ideal      | Produção, multi-usuário | Desenvolvimento, apps locais |
| Auto-increment | SERIAL                  | AUTOINCREMENT                |

## Problemas Comuns

### Arquivo de banco travado

Se o banco estiver travado, feche todas as conexões ou reinicie a aplicação.

### Erro de Compilação

Execute:

```bash
mvn clean install -U
```

## Melhorias Futuras

- [ ] Adicionar pool de conexões
- [ ] Implementar logging (SLF4J/Logback)
- [ ] Adicionar transações
- [ ] Adicionar validações de entrada
- [ ] Criar API REST
- [ ] Migração para PostgreSQL em produção

## Migração para PostgreSQL

Para migrar para PostgreSQL em produção:

1. Altere o `ConnectionFactory.java` com as credenciais do PostgreSQL
2. Atualize o `pom.xml` para usar o driver PostgreSQL
3. Ajuste os tipos de dados (INTEGER → SERIAL, TEXT → VARCHAR)

## Licença

Projeto educacional - Livre para uso e modificação

---

**Desenvolvido por Suelen** 🚀

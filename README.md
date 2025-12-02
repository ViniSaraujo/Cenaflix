# 🎬 Projeto Cenaflix

Sistema de gerenciamento para uma plataforma de streaming, desenvolvido em Java. O projeto abrange desde um CRUD básico com JDBC até um sistema de login e cadastro de podcasts utilizando JPA/Hibernate.

## 🛠️ Tecnologias Utilizadas

* **Java** (JDK 17+)
* **Apache NetBeans** (IDE)
* **MySQL** (Banco de Dados)
* **JDBC** (Conexão nativa)
* **JPA / Hibernate** (Persistência de Dados)
* **Swing** (Interface Gráfica)

## ⚙️ Funcionalidades

### Módulo de Filmes (JDBC)
- [x] Cadastro de filmes.
- [x] Listagem com filtro de busca por categoria.
- [x] Atualização e Exclusão de registros.

### Módulo de Podcasts (JPA)
- [x] Sistema de Login com níveis de permissão (Admin, Operador, Usuário).
- [x] Controle de acesso aos botões baseado no perfil.
- [x] Cadastro e Listagem de Podcasts.

## 🚀 Como Rodar o Projeto

### 1. Banco de Dados
1.  Certifique-se de ter o **MySQL Server** rodando.
2.  Crie o banco de dados e as tabelas executando o arquivo `script.sql` (disponível na raiz do projeto) no seu MySQL Workbench.
    * Nome do Banco: `ATIVIDADE1`

### 2. Configuração
1.  Clone este repositório.
2.  Abra o projeto no **NetBeans**.
3.  Verifique as credenciais do banco de dados:
    * No arquivo `src/br/com/cenaflix/dao/ConexaoDAO.java` (para JDBC).
    * No arquivo `src/META-INF/persistence.xml` (para JPA).
    * **Importante:** Atualize a senha do usuário `root` se for diferente da sua.

### 3. Execução
Execute o arquivo `TelaLogin.java` para iniciar a aplicação.

## 🔑 Acesso (Logins de Teste)

| Usuário | Senha | Permissão |
| :--- | :--- | :--- |
| **admin** | `admin123` | Acesso Total |
| **operador** | `op123` | Cadastrar e Listar |
| **usuario** | `user123` | Apenas Listar |

---
Desenvolvido por Vinicius Araujo

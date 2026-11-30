# 📝 TodoList — Gerenciador de Tarefas

Aplicação desktop de gerenciamento de tarefas desenvolvida em Java, com interface gráfica JavaFX e persistência de dados em SQLite. O projeto foi desenvolvido como atividade prática de programação Java, aplicando conceitos de orientação a objetos, Generics, JDBC e testes unitários.

## 📸 Demonstração

<img width="1280" height="963" alt="WhatsApp Image 2026-11-30 at 19 35 58" src="https://github.com/user-attachments/assets/c7267e08-ba09-475a-903f-6f8f51895a1d" /><img width="720" height="1280" alt="WhatsApp Image 2026-11-30 at 19 35 58 (1)" src="https://github.com/user-attachments/assets/f815747a-6d82-4b42-bbb6-5e8689148f12" />





🎬 **Vídeo de demonstração:** 
[Assistir ao vídeo](https://drive.google.com/file/d/1OY6DKCtWbjRuymWSUrN71OEr13-zHsq2/view?usp=drive_link)
[Assistir ao vídeo](https://drive.google.com/file/d/1Jot-sESmFQpgiL2EAyyB6lBI6ytX49ON/view?usp=drive_link)

## 🚀 Funcionalidades

- [x] Cadastro de tarefas
- [x] Listagem de tarefas
- [x] Edição de tarefas
- [x] Exclusão de tarefas
- [x] Marcação de tarefas como concluídas
- [x] Filtragem de tarefas
- [x] Persistência de dados com SQLite
- [x] Testes unitários

## 🛠️ Tecnologias utilizadas

- **Java** — desenvolvimento da aplicação e lógica de programação.
- **JavaFX** — construção da interface gráfica.
- **FXML** — estruturação dos componentes da interface.
- **CSS** — estilização da aplicação.
- **JDBC** — conexão e operações com banco de dados.
- **SQLite** — armazenamento persistente de dados.
- **Maven** — gerenciamento de dependências e execução do projeto.
- **JUnit 5** — testes unitários.

## 📚 Conceitos aplicados

- Programação Orientada a Objetos (POO).
- Generics e Wildcards (`?`, `? extends T` e `? super T`).
- Collections.
- CRUD (Create, Read, Update e Delete).
- PreparedStatements.
- Transações com commit e rollback.
- Tratamento de exceções.
- Organização em packages.
- Testes unitários.

## 🧪 Testes

O projeto possui testes unitários utilizando JUnit 5, abrangendo funcionalidades do modelo, operações de persistência e implementação de repositório genérico.

\<details> \<summary>Resultados dos testes\</summary>

- TarefaTest: 2 testes.
- TarefaDAOTest: 6 testes.
- GenericRepositoryTest: 6 testes.

**Total: 14 testes — 0 falhas e 0 erros.**

\</details>

## 📂 Estrutura do projeto

```text
TodoList/
├── src/
│   └── main/
│       ├── java/
│       └── resources/
├── test/
├── pom.xml
└── tasks.db
```

## ▶️ Como executar

1. Clone o repositório:

```bash
git clone (https://github.com/gleicekellynicacio-l/TodoList)
```

2. Abra o projeto no IntelliJ IDEA.

3. Aguarde o Maven carregar as dependências.

4. Execute a aplicação através da configuração Maven `javafx:run`.

## 👩‍💻 Desenvolvido por

**Gleice Kelly Nicácio**

Estudante de Análise e Desenvolvimento de Sistemas | Desenvolvedora em formação.

[GitHub](https://github.com/gleicekellynicacio-l)

---

Projeto acadêmico passado pelo IRede Java, desenvolvido para praticar Java, JavaFX, persistência de dados e testes de software.

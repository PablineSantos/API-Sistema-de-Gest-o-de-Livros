# 📚 Sistema de Biblioteca API

API REST desenvolvida com o Spring Framework para gerenciamento de livros.

Este projeto foi desenvolvido para fins de estudo, com foco em:

- Arquitetura em camadas (Controller, Service, Repository)
- Validações de domínio
- Manipulação de dados em memória
- Boas práticas em APIs REST
- Controle de regras de negócio

---

## 🚀 Tecnologias Utilizadas

- Java 21+
- Spring Boot
- Maven
- API REST
- Estrutura em memória (HashMap)

---

## 📂 Estrutura do Projeto

```
controller → Camada de entrada (HTTP)
service    → Regras de negócio
repository → Persistência em memória
domain     → Entidade Livro
```

---

## 📌 Funcionalidades

- ✅ Cadastrar livro
- ✅ Listar todos os livros
- ✅ Buscar livro por ID
- ✅ Atualizar livro
- ✅ Remover livro
- ✅ Marcar livro como disponível
- ✅ Marcar livro como indisponível
- ✅ Validação de ISBN (13 dígitos)
- ✅ Impedir cadastro de ISBN duplicado

---

## 📖 Modelo de Livro

```json
{
  "id": 0,
  "titulo": "Java Básico",
  "autor": "Maria Silva",
  "isbn": "1234567891234",
  "anoPublicacao": 2024,
  "disponivel": true
}
```

---

## 🔗 Endpoints

### ➕ Cadastrar Livro
```
POST /livros
```

**Body:**

```json
{
  "titulo": "Java Básico",
  "autor": "Maria Silva",
  "isbn": "1234567891234",
  "anoPublicacao": 2024,
  "disponivel": true
}
```

---

### 📚 Listar Livros
```
GET /livros
```

---

### 🔎 Buscar por ID
```
GET /livros/{id}
```

---

### ✏️ Atualizar Livro
```
PUT /livros/{id}
```

**Body:**

```json
{
  "titulo": "Java Avançado",
  "autor": "Maria Silva",
  "anoPublicacao": 2025,
  "disponivel": false
}
```

---

### ❌ Remover Livro
```
DELETE /livros/{id}
```

---

### 📕 Marcar como Indisponível
```
PATCH /livros/{id}/indisponivel
```

---

### 📗 Marcar como Disponível
```
PATCH /livros/{id}/disponivel
```

---

## 🧠 Conceitos Aplicados

- Separação de responsabilidades
- Manipulação de objetos por referência
- Validações na camada de domínio
- Tratamento de erros
- Controle de duplicidade por ISBN
- Estrutura preparada para futura migração para banco de dados (JPA)

---

## 📌 Observações

- Os dados são armazenados em memória (HashMap).
- Ao reiniciar a aplicação, os dados são perdidos.
- Projeto desenvolvido com fins educacionais.

---

## 👩‍💻 Autora

Desenvolvido por **Pabline Pereira** como parte dos estudos em desenvolvimento backend com Java e Spring Boot.

<div align="center">

# 🔐 Spring Security Lab

### Java Security | Spring Security | JWT Authentication

Laboratório de autenticação e autorização com **JWT** e **Spring Boot 3**, focado em segurança stateless, proteção de rotas e controle de acesso baseado em funções.

</div>

---

## 🛠️ Tecnologias Utilizadas

![Java](https://img.shields.io/badge/java-21-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.12-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-Authentication-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Auth0-black?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/postgres-18.0-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-Migration-CC0202?style=for-the-badge&logo=flyway&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-Productivity-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=ApacheMaven&logoColor=white)

---

## 🏗️ Arquitetura do Sistema

O projeto segue uma arquitetura em camadas para garantir separação de responsabilidades, clareza de implementação e facilidade de manutenção.

### **Security Config**
Configuração central do Spring Security, definindo políticas de **CSRF**, **CORS**, persistência **stateless** e a hierarquia de permissões por rota.

### **JWT Engine, TokenConfig**
Componente responsável pela geração e validação de tokens JWT, incluindo extração de claims personalizadas como `userId` e `roles`.

### **Security Filter**
Filtro customizado que intercepta cada requisição, valida a presença do Bearer Token e autentica o usuário no contexto de segurança do Spring.

---

## 🚀 Como Rodar o Projeto

### **Pré-requisitos**

- Java 21
- Maven 3.x
- PostgreSQL 17 ou 18 rodando localmente na porta 5432

### **Passo a passo**

#### **1. Clone o repositório**
```bash
git clone https://github.com/lucassena404/spring-security-lab.git
cd spring-security-lab
```

#### **2. Configure o banco de dados**
Certifique-se de que o banco `security_lab` existe no PostgreSQL. Caso necessário, ajuste as credenciais no arquivo `src/main/resources/application.properties`.

#### **3. Execute a aplicação**
```bash
mvn spring-boot:run
```

---

## 💡 Objetivo do Projeto

Este laboratório foi desenvolvido para praticar a implementação manual do fluxo de segurança em APIs REST, com foco em entender como o Spring Security gerencia a cadeia de filtros e como integrar JWT para manter a aplicação escalável e independente de sessão no servidor.

A proposta é consolidar fundamentos importantes de autenticação, autorização e proteção de rotas em aplicações backend Java.

---

## 📌 Funcionalidades

- Registro de usuários com criptografia de senha via BCrypt
- Autenticação com validação de credenciais e geração de token JWT
- Proteção de rotas com uso do cabeçalho `Authorization`
- Controle de acesso baseado em funções, diferenciando usuários comuns e administradores

---

## 🧪 Possíveis Melhorias Futuras

- Refresh Token para renovação de acesso sem novo login
- Redis Blacklist para invalidação de tokens em fluxos de logout
- Testes de integração com MockMvc para validação automatizada do fluxo de segurança

---

## 👨‍💻 Autor

Desenvolvido por **Lucas Sena** 🚀

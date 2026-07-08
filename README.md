# 📚 Sistema de Notas Escolar

Sistema web para gerenciamento acadêmico desenvolvido como Trabalho de Conclusão de Curso (TCC) do curso de Análise e Desenvolvimento de Sistemas.

O projeto tem como objetivo informatizar o processo de gerenciamento escolar de uma pequena instituição de ensino particular, permitindo o controle de alunos, professores, turmas, disciplinas, notas e boletins de forma simples, segura e eficiente.

---

# 📖 Sobre o Projeto

Atualmente muitas pequenas escolas ainda realizam o controle de notas, frequência e boletins utilizando planilhas ou processos manuais, o que dificulta a organização das informações e aumenta a possibilidade de erros.

Este sistema foi desenvolvido para atender uma escola particular de pequeno porte, proporcionando uma plataforma moderna para gerenciamento das informações acadêmicas.

O projeto busca reproduzir funcionalidades presentes em sistemas educacionais como o SIEPE, porém adaptadas às necessidades de uma instituição de ensino privada de bairro.

---

# 🎯 Objetivos

- Centralizar todas as informações acadêmicas.
- Facilitar o lançamento de notas.
- Automatizar o cálculo das médias.
- Gerar boletins automaticamente.
- Organizar alunos, professores e turmas.
- Disponibilizar acesso conforme o perfil do usuário.
- Reduzir processos manuais realizados pela secretaria escolar.

---

# 👥 Perfis de Usuário

## Administrador

Responsável pelo gerenciamento completo do sistema.

Funcionalidades:

- Cadastro de alunos
- Cadastro de professores
- Cadastro de turmas
- Cadastro de disciplinas
- Cadastro de usuários
- Gerenciamento do ano letivo
- Consulta de relatórios

---

## Professor

Responsável pelo gerenciamento das informações acadêmicas das turmas sob sua responsabilidade.

Funcionalidades:

- Visualizar turmas
- Visualizar alunos
- Lançar notas
- Editar notas
- Consultar boletins
- Registrar frequência (versão futura)

---

## Aluno / Responsável

Acesso somente para consulta.

Funcionalidades:

- Consultar boletim
- Visualizar notas
- Visualizar média
- Visualizar situação escolar

---

# 📌 Funcionalidades

- Autenticação de usuários
- Controle de permissões
- Cadastro de alunos
- Cadastro de professores
- Cadastro de disciplinas
- Cadastro de turmas
- Matrícula de alunos
- Lançamento de notas
- Cálculo automático da média
- Geração de boletim
- Consulta por aluno
- Consulta por turma

---

# 🛠 Tecnologias

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Bean Validation
- Maven

## Frontend

- Angular
- TypeScript
- Angular Material
- HTML
- CSS

## Banco de Dados

- PostgreSQL

---

# 🏗 Arquitetura

```
Angular

        │

 REST API

        │

Spring Boot

        │

Service Layer

        │

Repository (JPA)

        │

PostgreSQL
```

---

# 📂 Estrutura do Projeto

```
backend/

frontend/

docs/

database/

README.md
```

---

# 📋 Roadmap

## Versão 1.0

- [ ] Login
- [ ] Cadastro de usuários
- [ ] Cadastro de alunos
- [ ] Cadastro de professores
- [ ] Cadastro de disciplinas
- [ ] Cadastro de turmas

## Versão 2.0

- [ ] Matrículas
- [ ] Lançamento de notas
- [ ] Cálculo de médias
- [ ] Boletim

## Versão 3.0

- [ ] Frequência
- [ ] Relatórios
- [ ] Dashboard
- [ ] Histórico escolar

---

# 🔐 Segurança

O sistema utilizará autenticação baseada em JWT e controle de acesso por perfis de usuários através do Spring Security.

---

# 🎓 Trabalho de Conclusão de Curso

Este projeto está sendo desenvolvido como Trabalho de Conclusão de Curso (TCC) do curso de Análise e Desenvolvimento de Sistemas.

Além do objetivo acadêmico, o sistema será implantado em uma pequena escola particular, permitindo sua utilização em um ambiente real.

---

# 🚀 Autor

**Jamersom Fabrício**

Desenvolvedor Backend Java


---

# 📄 Licença

Projeto desenvolvido para fins acadêmicos e educacionais.
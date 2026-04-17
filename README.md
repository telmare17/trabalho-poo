<img width="1248" height="704" alt="image" src="https://github.com/user-attachments/assets/311fb041-37f2-4212-9b8c-7062828cb761" />

<h1 align="center"> 🏫 Sistema Escolar - POO </h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/POO-Conceitos-blue?style=for-the-badge" alt="POO"/>
</p>

## 💻 Sobre o Projeto
Este projeto é uma simulação de um sistema de cadastro escolar desenvolvido em **Java**. O objetivo principal foi aplicar na prática os quatro pilares fundamentais da **Programação Orientada a Objetos (POO)**, evoluindo de um cadastro simples até um modelo robusto, seguro e escalável.

*(💡 Dica: Arraste a imagem ou GIF do seu terminal rodando o código aqui no GitHub para que ele gere o link e substitua este texto)*

---

## ⚙️ Arquitetura e Conceitos Aplicados

O sistema foi estruturado para demonstrar a evolução do código, garantindo que "Pessoas" no sistema possuam comportamentos específicos dependendo de seus papéis (Aluno ou Professor).

* **Encapsulamento:** Proteção dos dados sensíveis (atributos `private`) e uso de métodos `Getters` e `Setters` para garantir regras de validação (ex: impedir que o nome ou matrícula fiquem vazios).
* **Herança:** Criação de uma superclasse `Pessoa` que compartilha atributos comuns (como `nome` e `identificador`) com as subclasses `Aluno` e `Professor`, evitando duplicação de código.
* **Polimorfismo:** Implementação do método `apresentar()` na classe base, que é sobrescrito (`@Override`) nas classes filhas. O sistema consegue iterar sobre uma lista genérica de pessoas e invocar a apresentação correta para cada tipo de usuário.
* **Abstração:** A classe `Pessoa` foi definida como `abstract`, impedindo a instanciação de uma pessoa genérica no sistema (afinal, na regra de negócios da escola, ou se é aluno ou professor).

*(💡 Dica: Se você fizer um Diagrama UML, adicione a imagem dele bem aqui!)*

---

## 📂 Estrutura de Arquivos

A estrutura do projeto está organizada da seguinte forma:

```text
📦 trabalho-poo
 ┣ 📂 src
 ┃ ┣ 📜 Aluno.java         # Subclasse com atributos de curso
 ┃ ┣ 📜 Main.java          # Simulação e testes do sistema
 ┃ ┣ 📜 Pessoa.java        # Superclasse abstrata com a regra de negócios base
 ┃ ┗ 📜 Professor.java     # Subclasse com atributos de disciplina
 ┗ 📜 README.md

# 💡 Assistente Inteligente do Comerciante

## 📌 Sobre o projeto

O **Assistente Inteligente do Comerciante** é uma aplicação desenvolvida em Java com o objetivo de auxiliar pequenos comerciantes na identificação de problemas comuns na gestão de seus negócios.

A aplicação funciona por meio de interações no terminal, permitindo que o usuário cadastre informações sobre seu estabelecimento, selecione uma dificuldade enfrentada e receba orientações de acordo com o problema e o segmento de atuação.

O projeto tem como foco a aplicação dos conceitos de Programação Orientada a Objetos (POO), organização de código e estruturas de dados em Java.

## 🚀 Funcionalidades

- 📝 Cadastro de comerciantes.
- 🏪 Cadastro de estabelecimentos.
- 📊 Identificação do segmento comercial.
- 🔎 Consulta dos dados cadastrados.
- ⚠️ Seleção de problemas enfrentados pelo negócio.
- 💡 Recomendações de acordo com o problema e o segmento do estabelecimento.
- 📦 Armazenamento temporário dos comerciantes utilizando ArrayList.

## 🎯 Problemas contemplados

O sistema oferece orientações para as seguintes situações:

- 📉 Baixo faturamento.
- 💰 Custos elevados.
- 👥 Poucos clientes.
- 📦 Controle de estoque.
- 📊 Organização financeira.

## 🛠️ Tecnologias utilizadas

- ☕ **Java:** linguagem de programação.
- 🧩 **Programação Orientada a Objetos (POO):** organização e estruturação do sistema.
- 📋 **ArrayList:** armazenamento temporário dos dados.
- 🔠 **Enum:** representação dos tipos de problemas.
- ⌨️ **Scanner:** entrada de dados pelo terminal.

## 📁 Estrutura do projeto

```text
AssistenteInteligenteComerciante/
│
└── src/
    ├── Main.java
    │
    ├── model/
    │   ├── Pessoa.java
    │   ├── Comerciante.java
    │   ├── Estabelecimento.java
    │   ├── TipoDeProblemas.java
    │   └── Orientacao.java
    │
    ├── service/
    │   └── OrientacaoService.java
    │
    ├── repository/
    │   └── ComercianteRepository.java
    │
    ├── console/
    │   └── MenuPrincipal.java
    │
    └── util/
        └── EntradaDados.java
```

## 🧠 Conceitos de POO aplicados

- **Encapsulamento:** utilização de atributos privados e métodos de acesso.
- **Herança:** a classe Comerciante herda características da classe Pessoa.
- **Abstração:** representação de entidades do sistema por meio de classes.
- **Composição:** a classe Comerciante possui um objeto Estabelecimento.
- **Construtores:** inicialização dos objetos.
- **Métodos:** separação das responsabilidades de cada classe.

## ⚙️ Como executar o projeto

### 📋 Pré-requisitos

- JDK instalado.
- IDE Java (IntelliJ IDEA, Eclipse ou VS Code) ou terminal.

### 💻 Compilação

Acesse a pasta `src` pelo terminal e execute:

```bash
javac -d out Main.java model/*.java service/*.java repository/*.java console/*.java util/*.java
```

### ▶️ Execução

```bash
java -cp out Main
```

## 💾 Armazenamento

Nesta versão, os dados são armazenados temporariamente em memória utilizando ArrayList.

Isso significa que os cadastros são perdidos quando a aplicação é encerrada. O projeto não utiliza banco de dados nesta etapa.

## 🎓 Objetivo de aprendizagem

Este projeto foi desenvolvido como prática de Java e Programação Orientada a Objetos, buscando aprimorar conhecimentos em modelagem de classes, relacionamentos entre objetos, organização em pacotes, lógica de programação e estruturas de dados.

## 🔮 Melhorias futuras

- Ampliar as opções de segmentos comerciais.
- Criar novas orientações para diferentes tipos de negócios.
- Implementar validações adicionais nos cadastros.
- Desenvolver persistência de dados com banco de dados.
- Aprimorar o mecanismo de recomendações.

---

**🚧 Projeto em desenvolvimento.**

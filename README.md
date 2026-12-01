# Sistema de Biblioteca

Sistema acadêmico desenvolvido em Java para gerenciamento de acervo, usuários e empréstimos de uma biblioteca.

O projeto possui uma interface gráfica com Swing e uma interface de terminal, ambas utilizando as mesmas classes de domínio.

## Funcionalidades

- Cadastro de itens: livros, revistas e DVDs
- Cadastro de usuários: alunos e professores
- Listagem do acervo
- Realização e devolução de empréstimos
- Listagem de empréstimos ativos
- Validação de códigos e matrículas duplicados
- Controle de disponibilidade dos itens
- Controle do limite de empréstimos por perfil
- Cálculo de prazos de devolução
- Tratamento de erros por meio de exceções personalizadas

## Regras de negócio

### Tipos de usuário

| Perfil | Limite de empréstimos |
|---|---:|
| Aluno | 3 itens |
| Professor | 10 itens |

### Prazos de empréstimo

| Tipo | Prazo |
|---|---:|
| Livro | 14 dias |
| Revista | 7 dias |
| DVD | 3 dias |

O usuário não pode emprestar mais itens que o limite permitido pelo seu perfil. Itens já emprestados não ficam disponíveis para um novo empréstimo. A devolução encerra o empréstimo ativo correspondente e torna o item disponível novamente.

## Interface gráfica

A classe `app.TelaBiblioteca` inicia uma janela construída com Swing.

A interface permite:

- Selecionar o tipo do item
- Cadastrar livro, revista ou DVD
- Listar todos os itens do acervo
- Validar campos obrigatórios e valores numéricos
- Impedir códigos negativos e duplicados

Os dados são armazenados apenas em memória durante a execução da tela.

## Interface de terminal

A classe `app.Main` inicia o sistema pelo console. O menu oferece:

1. Cadastrar livro
2. Cadastrar revista
3. Cadastrar DVD
4. Cadastrar usuário
5. Realizar empréstimo
6. Realizar devolução
7. Listar acervo
8. Listar empréstimos ativos
0. Encerrar o programa

Ao iniciar o terminal, o sistema já cria automaticamente:

- 3 itens no acervo
- 1 aluno com matrícula `101`
- 1 professor com matrícula `202`

## Estrutura do projeto

```text
ProjetoPOO/
├── src/
│   ├── module-info.java
│   ├── app/
│   │   ├── Main.java
│   │   └── TelaBiblioteca.java
│   ├── excecoes/
│   │   ├── ItemIndisponivelException.java
│   │   ├── LimiteDeEmprestimosException.java
│   │   └── NaoEncontradoException.java
│   └── modelo/
│       ├── Biblioteca.java
│       ├── DVD.java
│       ├── Emprestimo.java
│       ├── ItemAcervo.java
│       ├── Livro.java
│       ├── Revista.java
│       ├── TipoUsuario.java
│       └── Usuario.java
└── bin/
```

## Execução no Eclipse

### Pré-requisitos

- Java JDK 11 ou superior
- Eclipse IDE for Java Developers
- Projeto configurado como projeto Java modular

### Interface de terminal

1. Abra `src/app/Main.java`.
2. Clique com o botão direito no arquivo.
3. Selecione `Run As > Java Application`.

### Interface gráfica

1. Abra `src/app/TelaBiblioteca.java`.
2. Clique com o botão direito no arquivo.
3. Selecione `Run As > Java Application`.

## Principais classes

### `Biblioteca`

Centraliza os itens, usuários e empréstimos. Contém os métodos de cadastro, busca, empréstimo e devolução.

### `ItemAcervo`

Classe abstrata que representa um item do acervo. Implementa disponibilidade e fornece o método abstrato `prazoDias()`.

### `Livro`, `Revista` e `DVD`

Especializações de `ItemAcervo`, com atributos específicos:

- Livro: autor e ISBN
- Revista: edição
- DVD: duração em minutos

### `Usuario` e `TipoUsuario`

Representam o usuário e definem seu limite de empréstimos.

### `Emprestimo`

Relaciona usuário e item e registra a data de retirada e a data prevista de devolução.

## Exceções personalizadas

- `NaoEncontradoException`: usuário ou item não encontrado
- `ItemIndisponivelException`: tentativa de emprestar item indisponível
- `LimiteDeEmprestimosException`: limite de empréstimos excedido

## Testes manuais recomendados

### Terminal

- Listar acervo inicial
- Cadastrar livros, revistas e DVDs
- Cadastrar usuário aluno e professor
- Realizar empréstimo válido
- Tentar emprestar item indisponível
- Tentar ultrapassar o limite do usuário
- Realizar devolução válida
- Tentar devolver item sem empréstimo ativo
- Buscar usuário ou item inexistente
- Informar texto em campos numéricos

### Interface gráfica

- Listar os itens iniciais
- Cadastrar cada tipo de item
- Listar o acervo após cadastro
- Deixar campos obrigatórios vazios
- Informar código negativo ou duplicado
- Informar edição ou duração menor ou igual a zero
- Informar texto em campos numéricos
- Alternar entre os tipos de item

## Limitações

- Os dados não são persistidos em banco de dados ou arquivos.
- Ao fechar o programa, os cadastros feitos em memória são perdidos.
- Os usuários e empréstimos não possuem uma tela gráfica dedicada; essas operações estão disponíveis principalmente no terminal.
- O projeto depende da execução em Java com suporte a módulo e `java.desktop`.

## Tecnologias utilizadas

- Java
- Java Swing
- Java Modular
- Coleções da API Java
- Scanner para entrada pelo terminal
- Eclipse IDE

# 📚 Sistema de Biblioteca em Java

Um sistema simples de gerenciamento de biblioteca desenvolvido em Java, demonstrando conceitos fundamentais como **coleções (HashMap)**, **Streams da API Java 8**, **tratamento de exceções personalizadas** e **boas práticas de orientação a objetos**.

## 🚀 Funcionalidades

- ✅ Cadastro, remoção e consulta de **livros** e **usuários**
- ✅ Empréstimo de livros com controle de **prazo de devolução** (14 dias)
- ✅ Devolução com validação de **atraso** e cálculo de multa (R$ 2,00/dia)
- ✅ Filtros dinâmicos utilizando **Streams**:
    - Livros disponíveis / emprestados
    - Livros por autor
    - Livros emprestados a um usuário específico
    - Livros com atraso na devolução
- ✅ Exceções personalizadas para tratamento de erros específicos:
    - `LivroNaoEncontradoException`
    - `UsuarioNaoEncontradoException`
    - `LivroNaoDisponivelException`
    - `DevolucaoAtrasadaException`
- ✅ Estatísticas da biblioteca (total de livros, usuários, média de empréstimos etc.)

## 🛠️ Tecnologias Utilizadas

- Java 8 ou superior
- Collections Framework (`HashMap`, `ArrayList`)
- Stream API
- Programação Orientada a Objetos (POO)
- Tratamento de exceções customizadas

## 📁 Estrutura do Projeto
biblioteca/
├── Livro.java # Classe que representa um livro
├── Usuario.java # Classe que representa um usuário
├── Biblioteca.java # Classe principal com a lógica de negócio
├── exceptions/
│ ├── DevolucaoAtrasadaException.java
│ ├── LivroNaoDisponivelException.java
│ ├── LivroNaoEncontradoException.java
│ └── UsuarioNaoEncontradoException.java
└── Main.java # Classe para demonstração e testes

text

## 🔧 Como Executar

1. **Clone o repositório**:
   ```bash
   git clone https://github.com/seu-usuario/sistema-biblioteca.git
   cd sistema-biblioteca
Compile os arquivos:

bash
javac biblioteca/*.java biblioteca/exceptions/*.java
Execute a classe principal:

bash
java biblioteca.Main
O programa executará uma série de testes pré-definidos no método main, mostrando o funcionamento das principais funcionalidades.

📖 Exemplos de Uso
Adicionar um livro
java
Livro livro = new Livro("L001", "Dom Casmurro", "Machado de Assis", "978-85-1234-567-8");
biblioteca.adicionarLivro(livro);
Adicionar um usuário
java
Usuario usuario = new Usuario("U001", "João Silva", "joao@email.com", "(11) 99999-9999");
biblioteca.adicionarUsuario(usuario);
Realizar empréstimo
java
biblioteca.emprestarLivro("L001", "U001");
Devolver livro (com tratamento de atraso)
java
try {
biblioteca.devolverLivro("L001", "U001");
} catch (DevolucaoAtrasadaException e) {
System.out.println("Multa: R$ " + (e.getDiasAtraso() * 2));
}
Filtrar livros disponíveis com Streams
java
List<Livro> disponiveis = biblioteca.filtrarLivrosDisponiveis();
disponiveis.forEach(System.out::println);
🧪 Testes Demonstrados
A classe Main executa os seguintes testes:

Cadastro de livros e usuários

Empréstimo de livros

Filtragem de livros disponíveis/emprestados

Listagem de livros por autor

Devolução sem atraso

Verificação de livros atrasados e cálculo de multa

Exibição de estatísticas da biblioteca

📦 Estrutura de Dados
Livro: armazena informações como ID, título, autor, ISBN, disponibilidade, data de devolução e ID do usuário que o emprestou (apenas uma referência, evitando acoplamento circular).

Usuario: armazena ID, nome, e-mail, telefone e uma lista de IDs dos livros que possui emprestados.

Biblioteca: gerencia dois HashMaps: um para livros (chave = ID do livro) e outro para usuários (chave = ID do usuário).

🧠 Aprendizados Abordados
Uso de coleções (HashMap, ArrayList)

Streams para filtragem e manipulação de dados

Exceções personalizadas para erros de domínio

Encapsulamento e separação de responsabilidades

Referências fracas entre objetos (evitando ciclos)

🤝 Contribuição
Contribuições são bem-vindas! Sinta-se à vontade para abrir issues ou pull requests com melhorias, correções ou novas funcionalidades.

📄 Licença
Este projeto está sob a licença MIT. Consulte o arquivo LICENSE para mais informações.


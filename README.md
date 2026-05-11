# Banco POO

Este é um projeto simples de sistema bancário implementado em Java, utilizando princípios de Programação Orientada a Objetos (POO). O projeto demonstra conceitos como herança, polimorfismo, encapsulamento e interfaces através de classes como contas bancárias, clientes e serviços.

## Estrutura do Projeto

- **src/**: Contém o código-fonte Java.
  - **Main.java**: Classe principal para executar o programa.
  - **enums/**: Enumerações, como `TipoTransacao.java`.
  - **exception/**: Exceções personalizadas, como `SaldoInsuficienteException.java`.
  - **model/**: Modelos de dados, incluindo `Cliente.java`, `Conta.java`, `ContaCorrente.java` e `ContaPoupanca.java`.
  - **repository/**: Interfaces e implementações para persistência de dados, como `ContaRepository.java` e `ContaRepositoryEmMemoria.java`.
  - **service/**: Lógica de negócio, como `BancoService.java`.

- **bin/**: Diretório de saída para arquivos compilados (.class).

## Funcionalidades

- Gerenciamento de clientes e contas bancárias.
- Tipos de conta: Conta Corrente e Conta Poupança.
- Operações bancárias básicas: depósitos, saques e transferências.
- Tratamento de exceções, como saldo insuficiente.
- Repositório em memória para armazenamento temporário de dados.

## Pré-requisitos

- Java 21 ou superior instalado no sistema.

## Como Executar

1. Navegue até o diretório raiz do projeto:
   ```
   cd /caminho/para/banco-poo
   ```

2. Compile o projeto:
   ```
   javac -d bin src/**/*.java
   ```

3. Execute o programa:
   ```
   java -cp bin Main
   ```

## Exemplo de Uso

Após executar, o programa pode simular operações bancárias através da classe `Main.java`. Modifique o código conforme necessário para testar diferentes cenários.

## Contribuição

Sinta-se à vontade para contribuir com melhorias, correções de bugs ou novas funcionalidades. Abra uma issue ou envie um pull request.

## Licença

Este projeto é distribuído sob a licença MIT. Consulte o arquivo LICENSE para mais detalhes.
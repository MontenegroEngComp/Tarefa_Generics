# Coleção Genérica de Carros

Atividade do curso Desenvolvedor Back-End Java (EBAC), Módulo 17: uma lista que recebe qualquer tipo de carro, usando **generics** e uma classe abstrata.

**Autora:** Clarisse Montenegro

## Objetivo

Guardar objetos de classes diferentes em uma única coleção, sem abrir mão da verificação de tipos do compilador. A lista aceita `Honda`, `Toyota` e `Fiat`, e recusa tudo o que não for um carro.

## As classes

```mermaid
classDiagram
    class Carro {
        <<abstract>>
        -String modelo
        -int ano
        +getModelo() String
        +getAno() int
        +getMarca()* String
        +toString() String
    }
    Carro <|-- Honda
    Carro <|-- Toyota
    Carro <|-- Fiat
    Main ..> Carro : List~Carro~
```

| Classe | Papel |
|---|---|
| [Carro](src/generics/Carro.java) | Classe abstrata. Guarda o modelo e o ano e exige que cada filha informe a marca |
| [Honda](src/generics/Honda.java), [Toyota](src/generics/Toyota.java) e [Fiat](src/generics/Fiat.java) | Classes concretas. Cada uma implementa `getMarca()` |
| [Main](src/generics/Main.java) | Cria as listas e imprime os carros |

`Carro` é uma classe abstrata, e não uma interface, porque os carros compartilham atributos: uma interface não guarda o modelo e o ano de cada objeto.

## Onde os generics aparecem

### A lista é de `Carro`

```java
List<Carro> carros = new ArrayList<>();
carros.add(new Honda("Civic", 2022));
carros.add(new Toyota("Corolla", 2023));
carros.add(new Fiat("Argo", 2021));
```

O tipo entre `< >` define o que a lista aceita. Como `Honda`, `Toyota` e `Fiat` são filhas de `Carro`, objetos das três classes entram na mesma lista. Uma nova marca também entraria, sem mudar a lista.

### O método de impressão usa um wildcard

```java
public static void imprimirCarros(List<? extends Carro> carros)
```

Um `Honda` é um `Carro`, mas uma `List<Honda>` **não** é uma `List<Carro>`. Se fosse, seria possível adicionar um Fiat a uma lista de Honda. O wildcard `? extends Carro` significa "uma lista de `Carro` ou de alguma filha dele", e permite usar o mesmo método nos dois casos:

| Parâmetro do método | Aceita `List<Carro>` | Aceita `List<Honda>` |
|---|---|---|
| `List<Carro>` | Sim | Não |
| `List<? extends Carro>` | Sim | Sim |

Em troca, o método só pode ler a lista. Ele não consegue adicionar carros, porque o compilador não sabe qual é o tipo exato dela.

### O que o compilador recusa

Cada linha abaixo foi testada e não compila:

| Linha | Motivo |
|---|---|
| `carros.add("texto");` | `String` não é um `Carro` |
| `new Carro("Civic", 2022);` | Uma classe abstrata não pode ser instanciada |
| `List<Carro> lista = new ArrayList<Honda>();` | `ArrayList<Honda>` não é uma `List<Carro>` |

O erro aparece na compilação, antes de o programa ser executado.

## Ambiente

| Item | Versão |
|---|---|
| Java (JDK) | 11 ou superior |
| JDK usado nos testes | 21.0.13, com o código compilado também em modo de compatibilidade com o Java 11 (`--release 11`) |

O projeto usa só a biblioteca padrão do Java. Não há dependências para instalar.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_Generics.git
cd Tarefa_Generics
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -encoding UTF-8 -d out -sourcepath src src/generics/Main.java
java -cp out generics.Main
```

O primeiro comando gera os arquivos compilados na pasta `out/`, que fica fora do Git. O segundo inicia o programa.

## Saída

```text
Honda Civic (2022)
Toyota Corolla (2023)
Fiat Argo (2021)
Honda City (2024)
```

As três primeiras linhas vêm da `List<Carro>`. A última vem da `List<Honda>`, impressa pelo mesmo método.

## Limites do projeto

- Os carros são exemplos definidos no código. O programa não lê dados do console.
- O ano e o modelo não são validados.
- Os dados ficam só na memória durante a execução.

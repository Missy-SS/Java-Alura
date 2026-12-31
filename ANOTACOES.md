

### Primeira Aplicação Java

#### Convenção do código

 Convenção de código: conjunto de regras recomendadas para escrever código Java que é fácil de ler, entender e manter.

 São definidas pela Oracle

 - Nome de classes devem começar com letra maiúscula e usar a convenção PascalCase (Upper CamelCase)
  **MinhaClasse**

  - Nomes de métodos devem começar com letra minúscula e usar a convenão camelCase
  **meuMetodo()**

  - Nomes de constantes devem ser totalmente em letras maiúsculas, separadas por underline
 **MINHA_CONSTANTE**

 - Nomes de variáveis devem começar com letra minúscula e usar a convenção camelCase
 **minhaVariavel**

 - Todas as linhas de código devem ter no máximo 80 caracteres de largura para facilitar a leitura
 - Recomenda-se usar espaços em branco para separar operadores, palavras-chave e elementos de controle de fluxo
  **if (condicao) {**

  - Use comentários para documentar seu código, explicando o que ele faz e por que ele faz isso. Devem ser claros e concisos.
  
### Strings e Text Blocks

String = representa uma sequência de caracteres (texto).

#### Criação de Strings

String nome = "Alura";

É possível concatenar duas ou mais Strings utilizando o '+'

String saudacao = "Olá, ";
String nome = "Alura";
String mensagem = saudacao + nome + "!";

//Saída: "Olá, Alura!"

#### Comparação de Strings

O operador de comparação (==) verifica apenas se as duas variáveis *apontam para o mesmo objeto na memória*, e não para o conteúdo das strings. 

Para comparar o *conteúdo* das strings, é necessário usar o método **equals()**

String senha = "12345";
if (senha.equals("12345")) {
    System.out.println("Acesso autorizado!");
} else {
    System.out.println("Senha incorreta.");
}

#### Text Block
É uma forma de representar Strings que facilitam a escrita de textos com múltiplas linhas.

##### Sintaxe do Text Block
Basta utilizar três aspas duplas para delimitar o texto, seguidas de uma quebra de linha.

String mensagem = """
                  Olá, mundo!
                  Este é um Text Block.
                  Ele permite escrever textos com múltiplas linhas
                  sem precisar usar caracteres de escape ou quebras de linha manualmente ou concatenações.
                  """;

#### Formatação de Textos

Uma das maneiras mais comuns de formatar um texto em Java é com o método *format()*, da classe String.

Esse método permite formatar um texto utilizando diversos placeholders, que são representados pelo caractere *%* seguido de uma letra que indica o tipo de dado que será inserido no placeholder.

String nome = "Maria";
int idade = 30;
double valor = 55.9999;
System.out.println("String.format("Meu nome é %s, eu tenho %d anos e hoje gastei %.2f reais", nome, idade, valor));

//Saída formatada: "Meu nome é Maria, eu tenho 30 anos e hoje gastei 56,00 reais"

Também pode ser usado com Text Block, onde usa o método *formatted*, para informar as variáveis que deverão ser utilizadas no lugar dos placeholders.

String nome = "João";
int aulas = 4;

String mensagem = """
                  Olá, %s!
                  Boas vindas ao curso de Java.
                  Teremos %d aulas para te mostrar o que é preciso para você dar o seu primeiro mergulho na linguagem!
                  """.formatted(nome, aulas);

System.out.println(mensagem);

Saída formatada: 
Olá, João!

Boas vindas ao curso de Java.

Teremos 4 aulas para te mostrar o que é preciso para você dar o seu primeiro mergulho na linguagem!

**O Java possui palavras reservadas que não podem ser utilizadas fora de suas atribuições, como:**
- class;
- for;
- if
  
#### Casting

É um recurso utilizado em Java para converter um tipo de dado em outro. Pode ser feito de forma automática pelo compilador (**conversão implícita**), quando o tipo de dado de destino é compatível com o tipo de dado de origem, ou de forma manual (**conversão explícita**), utilizando o operador de casting.

É utilizado para permitir que tipos de dados incompatíveis possam ser utilizados em uma mesma operação ou expressão. Exemplo: se um método espera um parâmetro do tipo int e o valor que se deseja passar é do tipo *double*, é necessário fazer um casting para converter o valor em *int*.

#### Casting implícito
Realizado automaticamente pelo compilador quando o tipo de dado de origem é compatível com o tipo de dado de destino. 

O tipo double é maior que o tipo int e suporta todos os valores que o tipo int pode armazenar.

int x = 10;
double y = x;

#### Casting explícito
Realizado quando o tipo de dado de origem é incompatível com o tipo de dado de destino.

O tipo int não suporta todos os valores do tipo double.

double x = 10.5;
int y = (int) x;

#### Conversões

![alt text](image.png)

#### Classe Scanner

É utilizada para ler dados de entrada em um programa Java, dados que podem ser lidos a partir de arquivos, fluxos de entrada, Strings e até mesmo a entrada do usuário através do teclado.

Para usá-la é necessário importá-la no início do programa com: **import java.util.Scanner;**

public class ExemploScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.print("Digite o valor que pretende investir esse mês: ");
        double valor = scanner.nextDouble();

        System.out.println(nome + " que tem " + idade + " anos, irá investir R$ " + valor + " esse mês.");

        scanner.close();
    }
}

#### Classes e Objetos

**Classe**: É uma estrutura que define um tipo de objeto. A classe é como um molde, que define quais são as características (atributos) e comportamentos (métodos) que os objetos desse tipo vão possuir. Padroniza os objetos.

**Exemplo**
public class Pessoa {
    String nome;
    int idade;

    void fazAniversario() {
        idade++;
    }
}

**Objeto**: É uma instância de uma classe, representa informações na aplicação, para criar um objeto em Java, usamos a palavra reservada ***new*** seguida do nome da classe e de parênteses vazio.

**Exemplo**
Pessoa pessoa1 = new Pessoa();

Criamos um objeto a partir da classe **Pessoa**, guardamos na variável **pessoa1** uma referência a ele. Esse objeto vai possuir atributos como nome e idade, além do método fazAniversario(). Podemos representar uma pessoa.

**Exemplo**
Pessoa pessoa1 = new Pessoa();

pessoa1.nome = "Ana";
pessoa1.idade = 20;

System.out.println(pessoa1.nome + " tem " + pessoa1.idade + " anos");

pessoa1.fazAniversario();

System.out.println("A idade agora é: " + pessoa1.idade);

É possível criar vários objetos do tipo **Pessoa**, todo terão os mesmos atributos e métodos, pois são da mesma classe, mas todos com informações distintas.

**Exemplo**
Pessoa pessoa1 = new Pessoa();

pessoa1.nome = "Ana";
pessoa1.idade = 20;

System.out.println(pessoa1.nome + " tem " + pessoa1.idade + " anos");

pessoa1.fazAniversario();

System.out.println("A idade agora é: " + pessoa1.idade);

Pessoa pessoa2 = new Pessoa();

pessoa2.nome = "Carlos";
pessoa2.idade = 20;

System.out.println(pessoa2.nome + " tem " + pessoa2.idade + " anos");

pessoa2.fazAniversario();

System.out.println("A idade agora é: " + pessoa2.idade);

#### Modificadores de Acesso

##### Public

É o mais permissivo de todos. Uma classe, atributo ou método declarado como public pode ser acessado por qualquer classe em qualquer pacote. Pode ser utilizado livremente.


**Exemplo**
public class Conta {

    public double saldo;

    public void sacar(double valor){

    }
}

public class Principal {

    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.saldo = 300;
        c1.sacar(100);
    }
}

##### Default(Package-private)

É aquele que não especifica nenhum modificador de acesso. Quando nenhum modificador de acesso é especificado, a classe, atributo ou método pode ser acessado apenas pelas classes que estão no mesmo pacote.

**Exemplo**
package br.com.alura.conta;

public class Conta {

    double saldo;

    void sacar(double valor) {

    }
}

package br.com.alura.testes;

public class Principal {

    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.saldo = 300;
        c1.sacar(100);
    }
}

A classe Conta está em um pacote e a classe Principal em outro. A classe Conta pode ser instanciada dentro da classe Principal, pois ela possui o modificador de acesso public, mas o atributo saldo e o método sacar tem o modificador default e, não podem ser acessados de dentro da classe Principal.

##### Private

É o mais restritivo. Uma classe, atributo ou método declarado como private só pode ser acessado dentro da própria classe.

**Exemplo**
public class Conta {
    private double saldo;

    private void sacar(double valor){

    }
}


public class Principal {

    public static void main(String[] args){
        Conta c1 = new Conta();
        c1.saldo = 300;
        c1.sacar(100);
    }
}

O atributo saldo e o método sacar foram declarados como private, e não podem ser acessados de fora da própria classe Conta.

##### Pacote: Organiza código pela funcionalidade de suas classes
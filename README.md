# Java Recomeço

Passei um tempo longe dos estudos e decidi recomeçar Java do zero, desta vez com calma: um projeto de cada vez e sessões curtas, para ter constância sem me cansar. Este repositório guarda esse caminho.

## Meta

Me tornar programador Java e conseguir meu primeiro emprego na área, construindo uma base sólida nos fundamentos.

## Ambiente

- JDK 25 (LTS)
- IntelliJ IDEA
- Git e GitHub

## Exercícios

### 1. Apresentação (`Apresentacao.java`)
Meu primeiro programa: mostra meu nome e minha meta no console usando variáveis.

### 2. Recepção (`Recepcao.java` e `Recepcao2.java`)
Pergunta a idade e o nome da pessoa e mostra quantos anos ela terá daqui a 10 anos. O programa recusa texto no lugar de número, idade negativa e nome vazio, e repete só a pergunta que deu erro, cada uma com o seu próprio loop.

### 3. Métodos (`Metodos.java`)
Meus primeiros métodos: `mensagem()`, `cumprimentacao(nome)` e `somar(a, b)`. Foi aqui que entendi a diferença entre imprimir um resultado e devolvê-lo com `return`.

### 4. Recepção com métodos (`Recepcao3.java`)
A mesma recepção, reorganizada em partes pequenas e sem nenhum número escondido no código:
- `lerNumero(sc, pergunta, avisoDeNegativo)` lê e valida qualquer número inteiro não negativo. As mensagens entram como parâmetros, então o mesmo método serve para a idade, para os anos e para qualquer pergunta nova, com uma linha no `main`.
- `lerNome(sc)` devolve um nome válido.
- `calcularIdadeFutura(idade, numeroDeAnos)` devolve a idade daqui a essa quantidade de anos.

O `main` ficou curto e se lê quase como uma história.

## O que aprendi

**Básico do Java**
- O `javac` compila o código e o `java` executa. Erros de escrita e de tipos aparecem ao compilar, e erros como dividir por zero só aparecem ao rodar.
- O `main` é a porta de entrada do programa.
- `String` guarda textos e `int` guarda números inteiros.

**Leitura de dados**
- O `Scanner` lê o que o usuário digita.
- O `nextInt()` deixa o Enter na fila, e por isso o `nextLine()` seguinte "pula". Ler tudo com `nextLine()` e converter com `Integer.parseInt()` evita o problema.

**Controle de fluxo e erros**
- `try/catch` evita que o programa quebre com erros previstos, como digitar texto no lugar de número.
- `while` repete, `break` sai do loop e `continue` pula para a próxima volta.
- O programa executa uma linha de cada vez, de cima para baixo. Uma chamada de método só termina quando ele devolve o valor, então a linha seguinte espera.
- A variável só existe dentro das chaves onde nasceu (escopo), e só pode ser usada depois de criada.

**Métodos**
- Um método é uma receita com nome: escrevo uma vez e uso quantas vezes precisar.
- Os parâmetros são os ingredientes, cada um com tipo e nome, e um método pode receber vários, inclusive textos.
- Cada método tem as suas próprias variáveis. O que liga o `main` a um método é a entrega entre parênteses, e o nome do pote pode ser diferente dos dois lados.
- O `return` devolve o resultado para quem chamou, que decide o que fazer com ele. Uma chamada de método vira um valor e pode entrar em outra conta.
- Quando dois métodos são quase iguais, o que muda vira parâmetro e sobra um método só.

**Git**
- `add` separa o que vai no registro, `commit` grava e `push` envia para o GitHub.

## Próximos passos

- Escolher um novo assunto e começar um projeto pequeno.
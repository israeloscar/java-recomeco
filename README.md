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
A mesma recepção, reorganizada em partes pequenas, e agora sem nenhum número escondido no código:
- `lerIdade(sc)` devolve uma idade válida.
- `lerNome(sc)` devolve um nome válido.
- `lerAnos(sc)` devolve a quantidade de anos que a pessoa quer projetar.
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
- A variável só existe dentro das chaves onde nasceu (escopo), e só pode ser usada depois de criada. Um valor inicial como `-1` serve para marcar "ainda não preenchido".

**Métodos**
- Um método é uma receita com nome: escrevo uma vez e uso quantas vezes precisar.
- Os parâmetros são os ingredientes, cada um com tipo e nome, e um método pode receber mais de um.
- O `return` devolve o resultado para quem chamou, que decide o que fazer com ele. Uma chamada de método vira um valor e pode entrar em outra conta.
- Tirar um número fixo do código e passá-lo como parâmetro permite mudar o valor em um lugar só.

**Git**
- `add` separa o que vai no registro, `commit` grava e `push` envia para o GitHub.

## Próximos passos

- Unificar `lerIdade` e `lerAnos` em um único método, já que são quase iguais.
- Escolher um novo assunto e começar um projeto pequeno.# Java Recomeço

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
A mesma recepção, reorganizada em partes pequenas, e agora sem nenhum número escondido no código:
- `lerIdade(sc)` devolve uma idade válida.
- `lerNome(sc)` devolve um nome válido.
- `lerAnos(sc)` devolve a quantidade de anos que a pessoa quer projetar.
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
- A variável só existe dentro das chaves onde nasceu (escopo), e só pode ser usada depois de criada. Um valor inicial como `-1` serve para marcar "ainda não preenchido".

**Métodos**
- Um método é uma receita com nome: escrevo uma vez e uso quantas vezes precisar.
- Os parâmetros são os ingredientes, cada um com tipo e nome, e um método pode receber mais de um.
- O `return` devolve o resultado para quem chamou, que decide o que fazer com ele. Uma chamada de método vira um valor e pode entrar em outra conta.
- Tirar um número fixo do código e passá-lo como parâmetro permite mudar o valor em um lugar só.

**Git**
- `add` separa o que vai no registro, `commit` grava e `push` envia para o GitHub.

## Próximos passos

- Unificar `lerIdade` e `lerAnos` em um único método, já que são quase iguais.
- Escolher um novo assunto e começar um projeto pequeno.
# O que é Java

Nesta aula você vai entender o que é uma linguagem de programação, por que o Java existe e o que acontece entre o momento em que você escreve o código e o momento em que ele roda. Não há nada para instalar ainda. A ideia é montar o "mapa mental" que as próximas aulas vão usar.

## Por que precisamos de uma linguagem de programação

O processador do computador só entende **código de máquina**: sequências de números que representam instruções muito simples, como "some estes dois valores" ou "copie este dado para aquele lugar". Escrever um programa inteiro assim seria lento e muito fácil de errar.

Uma **linguagem de programação de alto nível**, como Java, Python ou JavaScript, permite escrever instruções num formato mais próximo do que as pessoas leem. Compare a mesma ideia em dois níveis:

```text
Alto nível (Java):     System.out.println("Olá!");
Código de máquina:     10110000 01100001 ... (milhares de números)
```

"Alto nível" quer dizer **longe dos detalhes do hardware**. Você diz *o que* quer ("mostre este texto na tela"), e as ferramentas da linguagem cuidam de *como* isso vira instruções para o processador.

O texto que você escreve numa linguagem de programação se chama **código-fonte**. Para o computador executar esse texto, alguém precisa traduzi-lo.

## Duas formas de traduzir: compilar e interpretar

Existem duas estratégias principais de tradução. Uma comparação ajuda:

- **Compilar** é como traduzir um livro inteiro antes de entregá-lo ao leitor. A tradução fica pronta num arquivo, e depois o leitor só lê.
- **Interpretar** é como ter um intérprete ao lado traduzindo frase por frase, enquanto a conversa acontece.

Linguagens como C são compiladas direto para código de máquina. O resultado é rápido, mas só funciona no tipo de processador e no sistema operacional para os quais foi compilado: um programa compilado para Windows não abre no macOS.

## O caminho do Java: bytecode e JVM

Java usa uma estratégia intermediária, que passa por um compilador e por uma máquina virtual:

1. Você escreve o código-fonte num arquivo com a extensão `.java`, por exemplo `Ola.java`.
2. O **compilador** `javac` lê esse arquivo, confere se ele segue as regras da linguagem e gera um arquivo `.class`. Esse arquivo contém **bytecode**: instruções para uma máquina imaginária, que não é o processador do seu computador.
3. A **JVM** (*Java Virtual Machine*, ou Máquina Virtual Java) é um programa instalado no seu computador que lê o bytecode e o executa.

```text
Ola.java  ──javac──►  Ola.class  ──JVM──►  programa rodando
(você escreve)        (bytecode)           (o que o usuário vê)
```

Uma boa forma de pensar no bytecode é como uma partitura musical. A partitura não é o som; ela descreve a música de um jeito padronizado. Qualquer músico treinado, em qualquer país, consegue tocá-la. A JVM é o músico: cada sistema operacional tem a sua, mas todas leem a mesma partitura.

> [!NOTE]
> A JVM não interpreta o bytecode o tempo todo. Enquanto o programa roda, ela percebe quais trechos são executados com mais frequência e traduz esses trechos para código de máquina do processador. O componente que faz isso é o **compilador JIT** (*just-in-time*, "na hora certa"). É um dos motivos de programas Java serem rápidos.

## Escreva uma vez, rode em qualquer lugar

Como o bytecode não depende do processador nem do sistema operacional, o **mesmo arquivo `.class`** roda no Windows, no Linux e no macOS. Só é preciso ter uma JVM instalada em cada um deles. Você não precisa recompilar o programa para cada sistema.

Esse é o lema clássico do Java: *write once, run anywhere* (escreva uma vez, rode em qualquer lugar).

A etapa de compilação também traz uma vantagem para quem está aprendendo: o `javac` confere o código **antes** de ele rodar. Se você escrever algo que não segue as regras, como esquecer um sinal ou guardar um texto onde se espera um número, o compilador avisa na hora, com o número da linha. Você vai aprender a ler essas mensagens nas próximas aulas.

## Onde o Java é usado

Java foi criado nos anos 1990 pela Sun Microsystems. Em 2010, a Sun foi comprada pela Oracle, que hoje coordena o desenvolvimento da linguagem junto com a comunidade (o projeto OpenJDK). Você encontra Java em:

- **Sistemas de empresas e bancos:** servidores que processam pagamentos, pedidos e cadastros.
- **Aplicativos Android:** a plataforma Android foi construída em torno do Java, e muitos aplicativos ainda usam a linguagem.
- **Ferramentas de dados:** projetos como Apache Kafka e Elasticsearch são escritos em Java.
- **Jogos:** a versão original do Minecraft é feita em Java.

## Versões e LTS

Uma nova versão do Java sai **a cada seis meses**. Nem todas recebem atenção por muito tempo:

- Versões comuns recebem correções só até a versão seguinte sair, ou seja, por cerca de seis meses.
- Algumas versões são **LTS** (*Long-Term Support*, suporte de longo prazo) e recebem correções de segurança por muitos anos. As LTS recentes são **8, 11, 17, 21 e 25**.

Empresas costumam usar versões LTS, porque não querem atualizar todos os sistemas a cada seis meses. Versões como 19, 20 e 22 não são LTS.

> [!TIP]
> Esta trilha usa o **Java 21**, uma versão LTS muito usada no mercado. Os exemplos também funcionam em versões mais novas. Quando um recurso só existir a partir de certa versão, a aula avisa, por exemplo: "Java 16+".

## Pratique

**1.** Coloque as etapas na ordem em que acontecem: (a) a JVM executa o programa; (b) você escreve `Ola.java`; (c) o `javac` gera `Ola.class`.

<details>
<summary>Ver resposta</summary>

**b → c → a.** Primeiro existe o código-fonte (`Ola.java`). O compilador `javac` o transforma em bytecode (`Ola.class`). Por último, a JVM executa esse bytecode.

</details>

**2.** Uma colega compilou um programa Java no Windows e mandou o arquivo `.class` para você, que usa Linux. Você precisa recompilar o código para rodar?

<details>
<summary>Ver resposta</summary>

Não. O bytecode do `.class` não depende do sistema operacional. Basta ter uma JVM instalada no Linux, numa versão igual ou mais nova que a usada para compilar.

</details>

**3.** Por que uma empresa preferiria o Java 21 ao Java 22 para um sistema que vai rodar por anos?

<details>
<summary>Ver resposta</summary>

O Java 21 é uma versão LTS e recebe correções de segurança por muitos anos. O Java 22 recebeu correções só até a versão 23 sair.

</details>

## Resumo

- O computador só executa código de máquina. Linguagens de alto nível, como Java, permitem escrever instruções legíveis por pessoas.
- O `javac` compila o código-fonte (`.java`) em **bytecode** (`.class`).
- A **JVM** executa o bytecode e, com o compilador JIT, traduz os trechos mais usados para código de máquina.
- O mesmo `.class` roda em qualquer sistema que tenha uma JVM: *escreva uma vez, rode em qualquer lugar*.
- Versões **LTS** (8, 11, 17, 21 e 25) têm suporte longo. Esta trilha usa o Java 21.

# Consultar o histórico

Registrar commits só vale a pena se você souber **consultá-los** depois. É assim que se responde a perguntas como: "quando essa instrução entrou no guia?", "como o arquivo era antes daquela mudança?" ou "o que exatamente mudou entre ontem e hoje?". Nesta aula você vai navegar pelo histórico, ver versões antigas de um arquivo e comparar commits, **sem alterar nada** na pasta.

## Apontando para commits antigos

Para consultar um commit, você precisa dizer qual. Há duas formas principais:

- **Pelo hash**, completo ou abreviado: `2af84a2`. É exato e vale em qualquer cópia do repositório, mas é longo e, no laboratório, diferente do mostrado na aula, porque os seus commits são outros.
- **Pela posição em relação ao HEAD**: `HEAD~1` é o commit **anterior** ao atual (o pai), `HEAD~2` é o anterior a esse (o "avô"), e assim por diante.

```text
HEAD~2  ←  HEAD~1  ←  HEAD
(mais antigo)        (o atual)
```

O til (`~`) seguido de um número quer dizer "volte tantos commits a partir daqui". A forma com `HEAD~n` é ótima para consultas rápidas, porque é curta e não exige copiar hashes. Lembre que ela é **relativa**: aponta para commits diferentes conforme a posição do HEAD. Para citar um commit para outra pessoa, use o hash.

## Comandos de consulta

| Comando | O que mostra |
|---|---|
| `git log --oneline` | a lista de commits, um por linha |
| `git log -2` | só os 2 commits mais recentes |
| `git log -- README.md` | só os commits que alteraram o `README.md` |
| `git show HEAD~1` | o commit anterior: autor, data, mensagem e mudanças |
| `git show HEAD~1:README.md` | o conteúdo do `README.md` **como era** no commit anterior |
| `git diff HEAD~1 HEAD` | as diferenças entre dois commits |
| `git log -1 --format=%s HEAD~1` | só a mensagem (`%s`, de *subject*) do commit indicado |

As opções podem ser combinadas: `git log -2 --oneline -- README.md` mostra, em uma linha cada, os dois últimos commits que mexeram no `README.md`.

> [!TIP]
> Todos esses comandos só **leem** o histórico. Nenhum deles muda arquivos na pasta ou cria commits. Você pode usá-los à vontade, sem medo.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 7. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 7) && cd "$aula"
```

O laboratório tem dois commits na branch `main`: o primeiro criou o `README.md` com `Abra o guia.`, e o segundo acrescentou uma orientação. Confira com `git log --oneline` (os hashes serão outros na sua máquina):

```text
2af84a2 Orienta a conferência da pasta
d35e3bd Cria a primeira instrução
```

## E1 · Preveja e experimente

Antes de rodar, preveja: as duas versões do `README.md` mostradas abaixo serão iguais?

```bash
git log -2 --oneline -- README.md
git show HEAD~1:README.md
git show HEAD:README.md
```

Saída esperada:

```text
2af84a2 Orienta a conferência da pasta
d35e3bd Cria a primeira instrução
Abra o guia.
Abra o guia.
Confira a pasta.
```

1. **`git log -2 --oneline -- README.md`** lista os dois commits que alteraram o `README.md`, do mais novo para o mais antigo.
2. **`git show HEAD~1:README.md`** mostra o arquivo como era no commit **anterior**: só `Abra o guia.`.
3. **`git show HEAD:README.md`** mostra o arquivo no commit **atual**, que já traz `Confira a pasta.`.

Repare que nenhum desses comandos alterou o `README.md` do disco. O `git show commit:arquivo` só **exibe** uma versão antiga; ele não a traz de volta para a pasta.

## E2 · Investigue uma variação

Em vez de olhar as duas versões inteiras e procurar a diferença com os olhos, peça ao Git para comparar os dois commits.

<details>
<summary>Ver solução comentada</summary>

```bash
git diff HEAD~1 HEAD -- README.md
```

```text
diff --git a/README.md b/README.md
index 8a2c68e..d87441b 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Confira a pasta.
```

Com dois commits, `git diff A B` mostra o que mudou de `A` para `B`. A orientação aparece com `+`: ela foi acrescentada no commit mais novo. Em arquivos longos, isso é muito mais prático que comparar as versões inteiras.

</details>

## E3 · Aplique em outra situação

Descubra a mensagem do commit anterior ao atual. Pela mensagem, qual foi o papel desse commit no projeto?

<details>
<summary>Ver uma pista</summary>

Use `git log` com `-1` (um commit só), o formato `--format=%s` (só a mensagem) e o commit `HEAD~1`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git log -1 --format=%s HEAD~1
```

```text
Cria a primeira instrução
```

Esse commit criou o documento, antes de a orientação ser acrescentada. Uma mensagem clara permite entender o papel de cada commit sem precisar abrir o diff. Outra forma de chegar à mesma informação é `git show HEAD~1`, que mostra também o autor, a data e a mudança.

</details>

## Resumo

- `HEAD~1` é o commit anterior ao atual; `HEAD~2`, o anterior a esse. Também dá para usar o hash.
- `git log` aceita limites (`-2`), formato resumido (`--oneline`) e filtro por arquivo (`-- README.md`).
- `git show commit:arquivo` exibe o arquivo como era naquele commit, sem alterar a pasta.
- `git diff A B` mostra o que mudou do commit `A` para o commit `B`.
- `git log -1 --format=%s commit` mostra só a mensagem do commit.
- Comandos de consulta nunca alteram arquivos nem o histórico.

[Preparação e fontes oficiais](#/git/referencia)

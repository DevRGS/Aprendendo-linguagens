# Resolver conflito de texto

Na aula anterior, a integração foi simples, porque só uma das branches tinha avançado. Mas, quando duas pessoas trabalham ao mesmo tempo, as duas branches costumam ganhar commits diferentes. Na maioria das vezes, o Git consegue combinar o trabalho sozinho. Quando as duas mudaram **a mesma linha** de jeitos diferentes, ele não tem como saber qual versão está certa e pede a sua decisão. Isso se chama **conflito**.

Conflitos assustam no começo, mas são normais e não destroem nada: o Git guarda as duas versões e espera você decidir. Nesta aula você vai provocar um conflito, entendê-lo e resolvê-lo.

## Branches que divergiram

Quando as duas branches avançaram desde o ponto em que se separaram, dizemos que elas **divergiram**:

```text
                 ┌── [Descreve o terminal]   ← main
[Cria a primeira instrução]
                 └── [Descreve o editor]     ← docs
```

Aqui não dá para fazer avanço rápido: a `main` tem um commit que a `docs` não tem, e vice-versa. O `git merge` então cria um **commit de merge**, um commit especial com **dois pais**, que junta as duas linhas:

```text
                 ┌── [Descreve o terminal] ──┐
[Cria a primeira instrução]                  ├── [commit de merge]  ← main
                 └── [Descreve o editor] ────┘
```

Se as mudanças das duas branches estiverem em arquivos diferentes, ou em partes diferentes do mesmo arquivo, o Git combina tudo sozinho. Nesse caso, antes de criar o commit de merge, ele abre o editor com a mensagem `Merge branch 'docs'` já preenchida. Salve e saia para concluir o merge (no Vim, **Esc**, depois `:wq` e **Enter**; veja o aviso sobre o Vim na aula 4). Para aceitar a mensagem padrão sem abrir o editor, use `git merge --no-edit branch`. O conflito só acontece quando as duas mexeram no **mesmo trecho**.

## Como o Git mostra um conflito

Quando há conflito, o merge **para no meio** e o Git escreve, dentro do próprio arquivo, as duas versões do trecho em disputa, separadas por **marcadores**:

```text
<<<<<<< HEAD
Abra o guia pelo terminal.
=======
Abra o guia no editor.
>>>>>>> docs
```

| Marcador | Significado |
|---|---|
| `<<<<<<< HEAD` | começo da versão da branch em que você está (a que recebe, aqui `main`) |
| `=======` | divisão entre as duas versões |
| `>>>>>>> docs` | fim da versão que veio da outra branch (`docs`) |

Resolver o conflito é **editar o arquivo** até ele ficar como deve ser: escolher uma das versões, combinar as duas ou escrever uma terceira, e **apagar os três marcadores**. Depois, você avisa o Git com `git add` e conclui o merge com `git commit`.

> [!TIP]
> Editores como o VS Code destacam os conflitos com cores e oferecem botões como **Accept Current Change** (manter a sua versão), **Accept Incoming Change** (manter a outra) e **Accept Both Changes** (manter as duas). Eles só editam o arquivo por você; o `git add` e o `git commit` continuam necessários.

Se quiser desistir e voltar ao estado de antes do merge, use `git merge --abort`.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 12. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 12) && cd "$aula"
```

O laboratório tem duas branches que divergiram. Na `main`, o `README.md` foi trocado para orientar pelo terminal. Na `docs`, a mesma linha foi trocada para orientar pelo editor. Você está na `main`. Confira com `git log --oneline --all --graph --decorate`:

```text
* 36b9cab (docs) Descreve o editor
| * 6d42417 (HEAD -> main) Descreve o terminal
|/  
* 77f9c82 Cria a primeira instrução
```

O desenho mostra as duas linhas saindo do mesmo commit inicial. O conflito no E1 é **esperado**. Digite os comandos um por vez no Bash.

## E1 · Preveja e experimente

```bash
git merge docs
git status --short
cat README.md
```

Saída esperada:

```text
Auto-merging README.md
CONFLICT (content): Merge conflict in README.md
Automatic merge failed; fix conflicts and then commit the result.
UU README.md
<<<<<<< HEAD
Abra o guia pelo terminal.
=======
Abra o guia no editor.
>>>>>>> docs
```

1. **`git merge docs`** tenta combinar as branches. O Git avisa: "conflito de conteúdo no `README.md`; a mesclagem automática falhou; corrija os conflitos e depois faça o commit do resultado". O merge fica **em andamento**.
2. **`git status --short`** mostra `UU README.md`. `UU` significa *unmerged*, "não mesclado": as duas branches modificaram o arquivo, e ele espera uma decisão.
3. **`cat README.md`** mostra as duas propostas entre os marcadores.

O `git status` completo também explica a situação e lembra as saídas possíveis:

```text
On branch main
You have unmerged paths.
  (fix conflicts and run "git commit")
  (use "git merge --abort" to abort the merge)

Unmerged paths:
  (use "git add <file>..." to mark resolution)
	both modified:   README.md

no changes added to commit (use "git add" and/or "git commit -a")
```

## E2 · Investigue uma variação

Antes de editar, recupere separadamente o texto de cada lado do conflito, para comparar as intenções com calma.

<details>
<summary>Ver uma pista</summary>

Durante um conflito, o índice guarda as duas versões em "posições" numeradas: a `2` é a sua versão (a da branch atual) e a `3` é a versão que está chegando. Use `git show :2:README.md` e `git show :3:README.md`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
git show :2:README.md
git show :3:README.md
```

```text
Abra o guia pelo terminal.
Abra o guia no editor.
```

A posição `:2:` mostra a versão da `main` (a branch em que você está), e a `:3:`, a versão da `docs`. As duas instruções são válidas: uma pessoa pode abrir o guia pelo terminal, outra pelo editor. A melhor resolução, aqui, preserva as duas.

</details>

## E3 · Aplique em outra situação

Escreva uma instrução que preserve os dois caminhos, sem marcadores, e conclua o merge. Depois, confirme que o commit de merge tem dois pais.

<details>
<summary>Ver uma pista</summary>

Depois de editar o arquivo, faltam o `git add` e o `git commit`. Para ver os pais de um commit, use `git log -1 --format=%P`: o `%P` (de *parents*) mostra os hashes dos pais. Outra forma é desenhar o histórico com `git log --oneline --graph`.

</details>

<details>
<summary>Ver solução comentada</summary>

```bash
echo 'Abra o guia pelo terminal ou no editor.' > README.md
git add README.md
git commit -m 'Concilia as duas formas de abrir o guia'
git log -1 --format=%P
```

```text
[main 80d0cd4] Concilia as duas formas de abrir o guia
6d42417574d8669e65213a8ffed90fb657720550 36b9cab447f2068cb838cfb7210fb8962254450f
```

1. O `echo ... >` substitui todo o conteúdo do arquivo, marcadores incluídos, pela instrução combinada. Num arquivo maior, você editaria só o trecho em conflito no editor.
2. O `git add README.md` avisa ao Git que o conflito desse arquivo foi resolvido.
3. O `git commit` conclui o merge, criando o commit de merge.
4. O `git log -1 --format=%P` mostra os **pais** do último commit (`%P`): são dois hashes, o da ponta da `main` e o da ponta da `docs`.

O desenho do histórico mostra as duas linhas se juntando:

```text
*   80d0cd4 (HEAD -> main) Concilia as duas formas de abrir o guia
|\  
| * 36b9cab (docs) Descreve o editor
* | 6d42417 Descreve o terminal
|/  
* 77f9c82 Cria a primeira instrução
```

Para treinar de novo numa cópia limpa, volte ao kit e repita a preparação da aula 12.

</details>

## Resumo

- Quando as duas branches avançaram, o `git merge` cria um **commit de merge**, com dois pais.
- Há **conflito** quando as duas branches mudaram o mesmo trecho. O merge para e espera a sua decisão.
- No arquivo, `<<<<<<< HEAD` marca a sua versão, `=======` separa e `>>>>>>> branch` fecha a versão que chegou.
- `git status` mostra `UU` (*unmerged*) para arquivos em conflito.
- Para resolver: edite o arquivo e apague os marcadores, rode `git add arquivo` e conclua com `git commit`.
- `git show :2:arquivo` e `git show :3:arquivo` mostram cada lado. `git merge --abort` desiste do merge.

[Preparação e fontes oficiais](#/git/referencia)

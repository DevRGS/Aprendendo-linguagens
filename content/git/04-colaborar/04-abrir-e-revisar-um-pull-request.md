# Abrir e revisar um pull request

Você já sabe enviar uma branch de proposta para o remoto. Mas como o time fica sabendo que ela existe, discute as mudanças e decide se ela entra na `main`? No GitHub, isso acontece num **pull request** (ou **PR**): um pedido para integrar uma branch em outra, com uma página própria para conversar sobre a proposta.

Nesta aula você vai praticar o ciclo de revisão: ler a proposta, comentar, corrigir e conferir a correção. A primeira parte funciona no laboratório, sem internet. Se você tiver uma conta no GitHub, também vai abrir um pull request de verdade.

## O que é um pull request

Um pull request reúne, numa página do GitHub:

- a **descrição** da proposta: qual problema ela resolve e como foi testada;
- os **commits** da branch de proposta;
- o **diff**, na aba **Files changed**, onde qualquer pessoa pode comentar linha por linha;
- a **conversa** entre quem propôs e quem revisa.

Todo pull request tem duas branches:

| Papel | Nome no GitHub | Nesta aula |
|---|---|---|
| A branch que **recebe** a mudança | **base** | `main` |
| A branch que **traz** a mudança | **compare** | `docs` |

O fluxo típico é: você abre o PR, alguém revisa e comenta, você corrige com **novos commits na mesma branch** e envia (`git push`), o PR se atualiza sozinho com os commits novos e, quando todos concordam, alguém clica em **Merge pull request** e a proposta entra na `main`.

> [!NOTE]
> O nome "pull request" vem da ideia de pedir a quem cuida do projeto que "puxe" (*pull*) as suas mudanças. No GitLab, o mesmo recurso se chama *merge request*.

## O diff com três pontos: `main...docs`

Para revisar uma proposta, o que interessa é **o que ela muda**. O comando `git diff main...docs`, com **três** pontos, mostra exatamente isso: as mudanças feitas em `docs` desde o ponto em que ela se separou da `main`. É o mesmo diff que o GitHub mostra na aba **Files changed**. Se a `main` tiver recebido outros commits nesse meio-tempo, eles não aparecem, porque não fazem parte da proposta.

## Prepare a prática

<a href="content/git/projetos/projeto.zip" download>Baixar material da trilha e projeto</a>

Abra o Bash na pasta do kit (veja a [aula 1](#/git/historico/identificar-o-repositorio)) e prepare a aula 16. Se o Bash ainda estiver aberto no laboratório de uma aula anterior, volte primeiro ao kit com `cd "$kit"`:

```bash
aula=$(bash preparar.sh 16) && cd "$aula"
```

O cenário começa na branch `docs`, que tem um commit de proposta acrescentando uma instrução ao guia. Confira com `git log --oneline --all --graph --decorate`:

```text
* 4982a7e (HEAD -> docs) Explica a abertura do guia
* f3ac222 (origin/main, main) Cria a primeira instrução
```

A revisão desta aula parte de uma pergunta de um leitor: **"Qual arquivo devo abrir?"**.

### Para a parte opcional no GitHub

Se quiser abrir o pull request de verdade, prepare antes:

1. **Uma conta no GitHub.** Crie gratuitamente em github.com, em **Sign up**.
2. **Um repositório de estudo vazio.** No GitHub, clique em **+** (canto superior direito) e depois em **New repository**. Dê um nome, como `estudo-pr`, e **não** marque a opção de criar README, `.gitignore` ou licença: o repositório precisa começar vazio. Depois de criá-lo, copie o endereço HTTPS mostrado na página, que termina em `.git`.
3. **Autenticação.** O GitHub não aceita mais a senha da conta no terminal.
   - **Windows:** o Git for Windows já traz o **Git Credential Manager**. No primeiro envio, abre uma janela para você entrar na sua conta pelo navegador e autorizar o acesso.
   - **macOS e Linux:** instale o **GitHub CLI**, o programa `gh`. No Ubuntu, use `sudo apt install gh` (se o apt não encontrar o pacote, siga as instruções de cli.github.com); no macOS e em outros sistemas, siga as instruções de cli.github.com. Depois, rode `gh auth login` e responda às perguntas: escolha **GitHub.com**, o protocolo **HTTPS**, responda **Y** quando ele perguntar se deve autenticar o Git com as suas credenciais (*Authenticate Git with your GitHub credentials?*) e escolha o login pelo navegador. Ele mostra um código de uso único: copie-o, pressione Enter, cole o código na página que abrir e confirme.

Use apenas o material fictício do laboratório. Se não tiver conta, faça o E1 e o E2 só no laboratório: o raciocínio da revisão é o mesmo.

## E1 · Preveja e experimente

Comece como revisor: veja quais commits a proposta traz e o que ela muda.

```bash
git log --oneline main..docs
git diff main...docs -- README.md
```

Saída esperada (o hash será outro):

```text
4982a7e Explica a abertura do guia
diff --git a/README.md b/README.md
index 8a2c68e..19754de 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Abra o arquivo.
```

1. **`git log --oneline main..docs`** mostra o único commit da proposta.
2. **`git diff main...docs -- README.md`** mostra o que ela muda desde que se separou da `main`: acrescenta a linha `Abra o arquivo.`.

Agora leia essa linha como alguém que nunca viu o projeto. **Qual** arquivo? Um leitor novo ficaria em dúvida. Esse é o tipo de problema que uma revisão deve apontar: o comentário "Qual arquivo devo abrir?" pede uma informação que dá para verificar.

### Abrindo o pull request no GitHub (opcional)

Se você tem conta e um repositório vazio, envie as duas branches para ele. O bloco abaixo pede o endereço do repositório: cole-o quando o terminal perguntar e pressione Enter. No Git Bash, o Ctrl+V não cola: use **Shift + Insert** ou clique com o botão direito e escolha **Paste**.

```bash
read -r -p "URL do seu repositório de estudo vazio: " url
git remote add github "$url"
git push github main
git push github docs
```

- `read -r -p "..." url` mostra a pergunta e guarda o que você digitar na variável `url`.
- `git remote add github "$url"` cadastra um **segundo** remoto, com o apelido `github`. O `origin` continua apontando para o laboratório.
- Os dois `git push` enviam a `main` e a `docs` para o seu repositório. No primeiro envio, o Git pode pedir para você entrar na conta do GitHub.

Depois, no navegador:

1. No seu repositório, abra a aba **Pull requests** e clique em **New pull request**.
2. Escolha **base: main** e **compare: docs**. O GitHub mostra os commits e o diff.
3. Clique em **Create pull request**. Escreva um título e uma descrição: qual é o problema, o que a proposta muda e como você testou a leitura. Confirme.
4. Abra a aba **Files changed**, passe o mouse sobre a linha `Abra o arquivo.`, clique no **+** azul que aparece ao lado e escreva o comentário do leitor: "Qual arquivo devo abrir?". Clique em **Add single comment** (ou **Comment**) para publicar; sem esse clique, o comentário fica só como rascunho. Se tiver um colega, peça que ele faça a revisão.

## E2 · Investigue uma variação

Agora troque de papel: você é quem propôs a mudança e precisa responder à revisão. Na mesma branch `docs`, deixe claro qual arquivo abrir, sem perder a instrução que já estava no guia.

<details>
<summary>Ver solução comentada</summary>

No laboratório:

```bash
printf 'Abra o guia.\nAbra o arquivo README.md.\n' > README.md
git add README.md
git commit -m 'Identifica o arquivo da instrução'
git diff main...docs -- README.md
```

```text
[docs c999dfa] Identifica o arquivo da instrução
 1 file changed, 1 insertion(+), 1 deletion(-)
diff --git a/README.md b/README.md
index 8a2c68e..df9730d 100644
--- a/README.md
+++ b/README.md
@@ -1 +1,2 @@
 Abra o guia.
+Abra o arquivo README.md.
```

- O `printf` escreve o arquivo inteiro de uma vez. Cada `\n` é uma quebra de linha, então o `README.md` fica com duas linhas: a instrução original e a nova, agora com o nome do arquivo.
- O commit novo entra na **mesma branch** da proposta. A resposta `1 insertion(+), 1 deletion(-)` mostra que, em relação ao commit anterior da `docs`, uma linha foi trocada.
- O `git diff main...docs` mostra o resultado final da proposta: `Abra o arquivo README.md.`. Agora o leitor sabe qual arquivo abrir.

Se você abriu o pull request no GitHub, envie o commit novo com `git push github docs` e recarregue a página do PR: o commit aparece na mesma conversa, e o diff se atualiza. Não é preciso abrir outro pull request.

</details>

## E3 · Aplique em outra situação

Volte ao papel de revisor e confira o texto atualizado. Outra pessoa precisa conseguir entender qual era o problema, localizar a correção e testar se a instrução ficou suficiente. Escreva a sua resposta de revisão. No GitHub, responda na mesma conversa do comentário. No laboratório, escreva a mensagem e guarde-a junto com o diff.

<details>
<summary>Ver solução comentada</summary>

Uma resposta possível: "O guia agora nomeia o README.md. Conferi a linha adicionada no diff e abri esse arquivo na raiz do projeto: a instrução ficou clara."

Uma boa resposta de revisão diz **o que** foi conferido e **como**, e não só "ok" ou "aprovado". Confira também o histórico da proposta com `git log --oneline main..docs`: ele mostra os dois commits, o inicial e a correção. No GitHub, os dois aparecem na aba **Commits** do pull request, e o diff da aba **Files changed** mostra o mesmo resultado final do `git diff main...docs`.

</details>

## Resumo

- Um **pull request** é um pedido, no GitHub, para integrar uma branch em outra, com descrição, commits, diff e conversa.
- A **base** recebe a mudança (`main`); a **compare** traz a mudança (`docs`).
- `git diff main...docs`, com três pontos, mostra o que a proposta muda desde que se separou da `main`, como a aba **Files changed**.
- Para responder a uma revisão, faça novos commits na **mesma branch** e envie. O PR se atualiza sozinho.
- Uma boa revisão aponta problemas verificáveis e diz o que foi conferido.
- Para enviar ao GitHub: repositório vazio, `git remote add github URL`, `git push github branch` e autenticação pelo navegador (Git Credential Manager ou `gh auth login`).

[Preparação e fontes oficiais](#/git/referencia)

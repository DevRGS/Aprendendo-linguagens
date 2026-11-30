# Bancada de Git e GitHub

Use Git 2.28 ou posterior e Bash. Confira com `git --version` e `bash --version`. No Windows, abra Git Bash após instalar Git for Windows ou use Bash no WSL. No macOS ou Linux, use Bash no terminal. Se faltar Git, siga o [guia de instalação do projeto Git](https://git-scm.com/downloads). Os exemplos trabalham com arquivos fictícios em diretórios temporários. Só a aula de pull request usa uma conta no GitHub.

<a href="content/git/projetos/projeto.zip" download>Baixar laboratório, material inicial e solução do projeto</a>

Extraia o pacote. Da pasta que contém `preparar.sh`, rode `aula=$(bash preparar.sh 1) && cd "$aula"`. Cada número cria um cenário novo. O script imprime o diretório do aluno e, nos módulos colaborativos, cria também um repositório central sem árvore de trabalho e uma cópia de colega. O nome e o e-mail de treinamento são locais. No primeiro cenário você os configura à mão. Para o desafio abra `projeto/README.md` do pacote.

| Dúvida | Inspeção |
|---|---|
| Onde estou? | `pwd`, depois `git rev-parse --show-toplevel` |
| O que entrará no próximo commit? | `git diff --cached` |
| Qual branch vou enviar? | `git branch --show-current` e `git remote -v` |
| O paginador ocupou a tela? | Pressione q para sair. |
| O Vim abriu num `git commit` sem `-m`? | Pressione Esc, digite `:q!` e Enter para cancelar. |
| Apareceu `LF will be replaced by CRLF`? | É um aviso do Windows sobre quebras de linha; pode ser ignorado. |
| Como colar no terminal? | Git Bash: Shift+Insert ou botão direito → Paste. Linux: Ctrl+Shift+V. macOS: Cmd+V. |

## Glossário

| Termo | Significado |
|---|---|
| Repositório | Pasta de projeto com histórico controlado pelo Git, guardado na pasta escondida `.git`. |
| Diretório de trabalho | Os arquivos como estão no disco, do jeito que você edita. |
| Índice (*staging area*) | A versão de cada arquivo que vai compor o próximo commit. O `git add` atualiza essa versão. |
| Commit | Registro permanente de uma versão do projeto, com autor, data, mensagem e o commit anterior (pai). |
| Hash | Identificador único de um commit, como `205300d`. É o mesmo em qualquer cópia do repositório. No laboratório, os seus commits são novos e têm hashes diferentes dos das aulas. |
| HEAD | O commit em que você está. Normalmente, a ponta da branch atual; em HEAD destacado, um commit indicado diretamente, sem passar por uma branch. |
| HEAD destacado | Quando o HEAD aponta direto para um commit, sem branch, por exemplo depois de clonar uma tag. |
| Branch | Linha de trabalho com nome; uma etiqueta que avança a cada commit novo. |
| Merge | Integração do trabalho de uma branch em outra. |
| Conflito | Quando duas branches mudaram o mesmo trecho e o Git precisa da sua decisão. |
| Remoto | Outra cópia do repositório, normalmente no GitHub, usada como ponto de encontro. `origin` é o apelido padrão. |
| Clone | Cópia completa de um repositório, com todo o histórico. |
| `origin/main` | A última posição conhecida da `main` do remoto, atualizada com `git fetch`. |
| Repositório *bare* | Repositório sem diretório de trabalho, só com o histórico, como um servidor. |
| Fetch, push | Buscar commits do remoto (`git fetch`) e enviar commits ao remoto (`git push`). |
| Acompanhamento (*upstream*) | Ligação entre uma branch local e a do remoto, criada com `git push -u`. |
| Revert | Commit novo que desfaz o efeito de outro, sem apagá-lo do histórico. |
| Pull request | Pedido, no GitHub, para integrar uma branch em outra, com revisão e conversa. |
| Tag | Nome fixo para um commit, usado para marcar versões entregues, como `v1.0`. |
| Tag anotada | Tag criada com `git tag -a`, que guarda autor, data e mensagem. |

| Ação | Comando |
|---|---|
| Criar repositório | `git init -b main` |
| Ver o estado | `git status` ou `git status --short` |
| Preparar | `git add arquivo` |
| Registrar | `git commit -m 'mensagem'` |
| Ver o histórico | `git log --oneline` |
| Comparar | `git diff` (disco × índice), `git diff --cached` (índice × commit) |
| Criar e trocar de branch | `git switch -c nome`, `git switch nome` |
| Integrar | `git merge branch` |
| Clonar | `git clone endereço pasta` |
| Buscar e integrar | `git fetch origin`, depois `git merge --ff-only origin/main` |
| Enviar | `git push -u origin branch` (depois, só `git push`) |
| Envio recusado | `git fetch origin`, `git merge --no-edit origin/main`, `git push` |
| Revisar uma proposta | `git diff main...docs` |
| Ver branches e tags do remoto | `git ls-remote origin` |
| Desfazer um commit publicado | `git revert --no-edit commit` |
| Marcar versão | `git tag -a v1.0 -m 'mensagem'` e `git push origin v1.0` |

[Pro Git, livro em português](https://git-scm.com/book/pt-br/v2) · [Manual oficial dos comandos Git](https://git-scm.com/docs/git) · [Criar um pull request no GitHub](https://docs.github.com/pt/pull-requests/how-tos/create-pull-requests/creating-a-pull-request)

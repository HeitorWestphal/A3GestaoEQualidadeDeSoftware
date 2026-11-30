# Roteiro da apresentação

- **30/11/2026:** socialização em aula. Todos ficam presentes durante toda a aula.
- **03/12/2026:** apresentação na Mostra da A3 — **ExpoTechArq** (pontos extras). Ver a [versão para a mostra](#versão-para-a-expotecharq-0312) no fim.

Tempo total de **10 minutos** (variação de 2 min). Todos falam e **todos demonstram uma parte do software em execução** (1,5 ponto). A sequência segue os tópicos obrigatórios do enunciado: capa, sumário, requisitos, demonstração (com integração contínua e automação dos testes), issues, evolução antes e depois do quality gate e conclusão (1,0 ponto pela sequência lógica no tempo).

**Abertura obrigatória (0,5 ponto):** cada integrante se apresenta com nome, semestre e curso.

## Slides e falas

| # | Slide | Quem | Tempo |
|---|-------|------|-------|
| 1 | Capa e identificação | Todos | 0:40 |
| 2 | Sumário e problema atendido | **Ian** | 0:30 |
| 3 | Requisitos funcionais e não funcionais | **Ian** | 0:50 |
| 4 | Demo: cadastro de livro | Heitor | 0:40 |
| 5 | Demo: cadastro de leitor | João Víctor | 0:40 |
| 6 | Demo: consulta ao acervo | **Ian** | 0:40 |
| 7 | Demo: empréstimo aceito e recusado | João Gabriel | 0:50 |
| 8 | Demo: devolução e multa | Bruno | 0:40 |
| 9 | Demo: histórico do leitor e relatório de atrasos | João Pedro | 0:40 |
| 10 | Integração contínua (GitHub Actions) | Bruno | 0:40 |
| 11 | Automação dos testes e cobertura | João Gabriel | 0:40 |
| 12 | Principais issues detectadas e corrigidas | João Pedro | 0:45 |
| 13 | Evolução: antes e depois do quality gate | **Ian** | 0:50 |
| 14 | Conclusão e lições aprendidas | Heitor e João Víctor | 0:40 |
| | **Total** | | **9:45** |

Tempo de fala por integrante, sem contar a abertura: Ian 2:50; João Gabriel 1:30; Bruno 1:20; João Pedro 1:25; Heitor 1:00; João Víctor 1:00.

### 1. Capa e identificação — todos (0:40)
Título "Sistema de Biblioteca: plano e execução de testes com integração contínua e análise estática", UNISUL, prof. Jorge Werner. Cada um diz **nome, semestre e curso**, na ordem da tabela: “Fulano, 6º semestre de Ciência da Computação”.

### 2. Sumário e problema atendido — Ian (0:30)
- Mostrar os tópicos da apresentação.
- "Bibliotecas pequenas controlam empréstimos em planilha ou caderno, e isso gera livro perdido, empréstimo sem devolução e ninguém sabe o que está disponível. Nosso sistema centraliza livros, leitores, empréstimos e devoluções e aplica as regras da biblioteca automaticamente."

### 3. Requisitos funcionais e não funcionais — Ian (0:50)
- **Funcionais:** RF01 cadastrar livro, RF02 cadastrar leitor, RF03 consultar acervo, RF04 emprestar, RF05 devolver com multa, RF06 atrasos e histórico.
- **Regras:** ISBN válido e único; só empresta com exemplar disponível; no máximo 3 empréstimos por leitor; prazo de 7 dias; quem está em atraso não pega outro livro; multa de R$ 1,00 por dia.
- **Não funcionais (qualidade):** confiabilidade (cobertura mínima de 75%), manutenibilidade (quality gate do SonarCloud), segurança (validação das entradas e dados pessoais fictícios, pensando na LGPD) e usabilidade (mensagens de erro claras).

### 4 a 9. Demonstração — um programa aberto do começo ao fim
Rodar `java -jar target/sistema-biblioteca-0.1.0-SNAPSHOT.jar` **uma vez só**: cada demo usa os dados da anterior. Dados: ISBN `9788535914849`, CPF `529.982.247-25`.

| # | Quem | O que digitar / mostrar | O que falar |
|---|------|-------------------------|-------------|
| 4 | Heitor | Opção 1: *Dom Casmurro*, Machado de Assis, `9788535914849`, 1899, **1** exemplar. Repetir o ISBN. | "O ISBN é validado pelo dígito verificador e não pode repetir." |
| 5 | João Víctor | Opção 4: Ana Souza, `529.982.247-25`, ana@exemplo.com. Depois um CPF inválido (`111.111.111-11`). | "O CPF é validado pelos dígitos verificadores e o e-mail pelo formato." |
| 6 | **Ian** | Opção 2 → 2 (título) → `casmurro`: aparece `[1/1 disponíveis]`. Opção 2 → 3 (autor) → `machado`. | "A busca ignora maiúsculas e aceita parte do texto, e mostra quantos exemplares estão disponíveis. O menu inteiro foi a base onde todos ligaram suas funcionalidades." |
| 7 | João Gabriel | Opção 5: CPF e ISBN → registrado até daqui a 7 dias. Repetir → **"Livro indisponível"**. Opção 2 → acervo em `[0/1]`. | "A recusa não altera nada: a disponibilidade continua 0 e nenhum empréstimo é criado." |
| 8 | Bruno | Opção 6: CPF e ISBN → "Sem multa". Opção 2 → acervo volta para `[1/1]`. | "Com atraso, a multa é R$ 1,00 por dia; o teste com 2 dias de atraso confere R$ 2,00." |
| 9 | João Pedro | Opção 7: CPF → empréstimo com situação "Devolvido". Opção 3: "Nenhum empréstimo em atraso". | "O atraso depende da data, então nos testes usamos um relógio fixo para simular empréstimos vencidos." |

### 10. Integração contínua — Bruno (0:40)
Aba do **GitHub Actions** com a última execução verde. "A cada push e pull request o GitHub Actions compila, roda todos os testes, confere a cobertura mínima com o JaCoCo e executa a análise do SonarCloud. Se o quality gate reprova, o pipeline falha e o PR não entra."

### 11. Automação dos testes e cobertura — João Gabriel (0:40)
Rodar `./mvnw verify` (ou mostrar o resumo do CI) e o relatório do JaCoCo. "São 205 testes: unitários, de integração e um teste que faz o fluxo completo pelo menu. A cobertura é de 99,4%, e o build falha se ficar abaixo de 75%."

### 12. Principais issues detectadas e corrigidas — João Pedro (0:45)
Aba das **issues fechadas**.
- Issues do professor: #1 (fluxo de empréstimo integrado) e #2 (comprovar o quality gate).
- SonarCloud apontou 2 bugs **nos testes**: um comparava o objeto com ele mesmo e outro comparava tipos diferentes, então passavam sempre.
- Um teste sem nenhuma asserção e 5 code smells no script do CI.
- "Todas as issues estão fechadas."

### 13. Evolução: antes e depois do quality gate — Ian (0:50)
Painel do **SonarCloud** e a tabela "Antes e depois" de [qualidade.md](qualidade.md#antes-e-depois-do-quality-gate).
- **Antes (26/10):** confiabilidade **D**, 2 bugs, 1 code smell, 291 linhas, 43 testes.
- **Depois (30/11):** tudo **A**, 0 problemas, 1.146 linhas, 205 testes, 99,4% de cobertura.
- "O quality gate barrou o meu próprio PR do menu: o código novo tinha 68,2% de cobertura e o mínimo é 80%. Escrevi os testes dos caminhos de erro e só então o PR entrou. Foi aí que a gente viu que o gate funciona de verdade."

### 14. Conclusão — Heitor e João Víctor (0:40)
- **Heitor:** "Todos os critérios foram atingidos: cobertura de 99,4%, quality gate aprovado e todas as issues resolvidas."
- **João Víctor:** "A maior lição foi que cobertura alta não garante teste bom; a análise estática achou testes que não verificavam nada. Como próximos passos: banco de dados, interface web e autenticação."

## Preparação

- [ ] Slides com os 14 tópicos acima, exportados em PDF.
- [ ] Ensaiar cronometrando: 10 min ± 2.
- [ ] Deixar a aplicação compilada (`./mvnw verify`) e o terminal com fonte grande.
- [ ] Abas abertas: Actions (última execução verde), SonarCloud, issues fechadas e o relatório do JaCoCo (`target/site/jacoco/index.html`).
- [ ] Se um demo der erro de digitação, seguir em frente: a opção 0 volta e nada quebra.

## Versão para a ExpoTechArq (03/12)

Na mostra o público passa pelo estande e fica poucos minutos, então a apresentação vira uma conversa curta que se repete. Revezar em duplas, para todos participarem.

1. **Gancho (30 s):** "Já pegou livro em biblioteca e ninguém sabia se tinha exemplar? Nosso sistema controla isso, e o mais importante: ele é testado automaticamente a cada alteração."
2. **Demo rápida (1 min):** cadastrar livro com 1 exemplar e leitor, emprestar, tentar de novo e mostrar a recusa, devolver.
3. **Qualidade (1 min):** mostrar o selo verde do quality gate no README, o painel do SonarCloud (tudo A, 99,4% de cobertura) e uma execução do GitHub Actions.
4. **História para contar:** "a análise estática achou bugs nos nossos próprios testes, mesmo com 99% de cobertura" e "o quality gate barrou um PR com teste de menos".

Levar o notebook carregado, o projeto já compilado e as abas abertas sem depender da internet: deixar prints do SonarCloud e do Actions salvos como reserva.

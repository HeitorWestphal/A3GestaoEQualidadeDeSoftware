# Relatório final — estrutura e textos-base

> Base do trabalho escrito da A3 (entrega em PDF até 29/11/2026, no modelo de TCC do caderno de metodologia da UNISUL). Os textos daqui são passados para o modelo e formatados lá. O capítulo 2 vem do [plano de testes](plano-de-testes.md).

## Elementos pré-textuais

**Capa / folha de rosto**

- UNIVERSIDADE DO SUL DE SANTA CATARINA – UNISUL
- Curso: Ciência da Computação, 6º semestre
- Unidade Curricular: Gestão e Qualidade de Software. Professor: Jorge Werner
- Integrantes:
  - Heitor Della Barba Westphal (RA 1072410915)
  - João Víctor Muniz da Silva (RA 1072413992)
  - Ian Santiago Silveira (RA 1072410937)
  - João Gabriel Weber dos Santos Verona (RA 10724265816)
  - Bruno Hudson Siebert Costa (RA 1072419878)
  - João Pedro Nobile dos Santos (RA 1072411014)
- Título: **SISTEMA DE BIBLIOTECA: PLANO E EXECUÇÃO DE TESTES COM INTEGRAÇÃO CONTÍNUA E ANÁLISE ESTÁTICA**
- [Cidade], 2026

**Sumário:** gerado automaticamente no modelo.

## 1 Introdução

A transformação digital levou as equipes de desenvolvimento a adotar práticas ágeis e de DevOps, em que integração contínua, automação de testes e análise estática de código garantem que o software seja entregue rápido e com qualidade. Nesse cenário, a qualidade deixa de ser uma etapa final e passa a acompanhar todo o ciclo de desenvolvimento (*shift-left testing*).

Este trabalho aplica essas práticas no desenvolvimento de um **Sistema de Biblioteca**. Bibliotecas pequenas, como as escolares, comunitárias e de empresas, costumam controlar acervo e empréstimos em planilhas ou cadernos. Isso gera perda de livros, empréstimos sem devolução e falta de informação sobre a disponibilidade do acervo. O sistema centraliza o cadastro de livros e leitores e controla empréstimos e devoluções, aplicando regras como limite de empréstimos por leitor, prazo de devolução e multa por atraso.

O **objetivo geral** é planejar e executar os testes do sistema, garantindo pelo menos 75% de cobertura do código-fonte e aprovação no *quality gate* da análise estática. Os **objetivos específicos** são:

1. levantar os requisitos funcionais e de qualidade do sistema;
2. elaborar um plano de testes com testes unitários, de integração e de sistema;
3. automatizar a execução dos testes com integração contínua (GitHub Actions);
4. aplicar análise estática de código (SonarCloud) e corrigir os problemas encontrados;
5. gerenciar a configuração do software com controle de versão no GitHub.

O sistema foi desenvolvido em Java 21, com Maven, JUnit 5 e JaCoCo. O trabalho está organizado da seguinte forma:

- o capítulo 2 apresenta o plano de testes, do objetivo ao controle de versão;
- o capítulo 3 traz as conclusões e lições aprendidas.

## 2 Desenvolvimento (plano de testes)

Conteúdo em [plano-de-testes.md](plano-de-testes.md), seções 2.1 a 2.13. Antes da entrega, completar:

- [x] 2.9: links dos testes de cada integrante (tabela do README). Atualizados depois das issues #21 a #25.
- [x] 2.10: cobertura final (99,4%) e quality gate aprovado, na tabela "Resultado final" do plano de testes. Incluir print do SonarCloud e do resumo do CI.
- [x] 2.12: problemas encontrados e corrigidos e tabela "Antes e depois" em [qualidade.md](qualidade.md).
- [ ] Prints: execução do CI no GitHub Actions, relatório do JaCoCo, painel do SonarCloud, lista de issues fechadas.

## 3 Conclusão

Os objetivos do trabalho foram atingidos. O Sistema de Biblioteca implementa os seis requisitos funcionais previstos (cadastro de livros e leitores, consulta ao acervo, empréstimo, devolução com multa e relatórios de atraso e histórico) e as seis regras de negócio, e todo o fluxo pode ser executado pelo menu de console. A versão final tem **205 testes automatizados**, entre unitários, de integração e de fluxo completo pelo menu, e **99,4% de cobertura de linhas**, bem acima dos 75% exigidos. O **quality gate do SonarCloud foi aprovado** com nota A em confiabilidade, segurança e manutenibilidade, sem bugs, vulnerabilidades, code smells ou duplicações, e **todas as issues** do repositório foram resolvidas.

A análise estática encontrou problemas que os testes sozinhos não mostravam. Na primeira análise, a confiabilidade estava com nota D por causa de dois bugs, e os dois estavam **nos próprios testes**: um comparava um objeto com ele mesmo e outro comparava objetos de tipos diferentes, então passavam sempre. A cobertura já era de 99%, o que mostra que **cobertura alta não garante testes úteis**. Mais tarde, o quality gate barrou um pull request do menu de console que tinha só 68,2% de cobertura no código novo, e o merge só aconteceu depois que os testes dos caminhos de erro foram escritos. Ao longo do projeto o código cresceu de 291 para 1.146 linhas, sem perder a nota A em nenhuma medida.

Entre as lições aprendidas, destacam-se:

- **Integração contínua desde o primeiro dia:** com testes e análise rodando em todo push e pull request, os problemas aparecem no momento em que são criados, quando ainda são baratos de corrigir.
- **O quality gate precisa ser verificado de fato:** no início a análise rodava, mas o CI não conferia o resultado. Só depois de o pipeline passar a falhar com o gate reprovado ele virou um critério real.
- **Testes como documentação:** escrever os critérios de aceitação antes do código e ligar cada um a um teste deixou claro o que cada parte do sistema deveria fazer.
- **Trabalho em equipe com Git:** branches por funcionalidade, pull requests e Conventional Commits permitiram que seis pessoas trabalhassem em paralelo. Os conflitos no menu, onde todos mexiam, foram resolvidos com integrações pequenas e em sequência. O cuidado com segredos também foi um aprendizado: um token do SonarCloud exposto foi revogado e substituído por um segredo do repositório.
- **Planejamento e dependências:** o empréstimo dependia do cadastro de leitor e atrasou cerca de duas semanas em relação ao cronograma. Mapear as dependências no início ajudou a reorganizar a ordem das entregas.

Como trabalhos futuros, propõem-se a persistência dos dados em banco de dados (com testes de integração do repositório), uma interface web ou gráfica, autenticação do bibliotecário e notificação automática dos leitores com empréstimos próximos do vencimento.

## Referências

APACHE SOFTWARE FOUNDATION. **Apache Maven**. Disponível em: https://maven.apache.org. Acesso em: 26 out. 2026.

GITHUB. **GitHub Actions documentation**. Disponível em: https://docs.github.com/actions. Acesso em: 26 out. 2026.

JACOCO. **JaCoCo Java Code Coverage Library**. Disponível em: https://www.jacoco.org/jacoco. Acesso em: 26 out. 2026.

JUNIT. **JUnit 5 User Guide**. Disponível em: https://junit.org/junit5/docs/current/user-guide. Acesso em: 26 out. 2026.

PRESSMAN, Roger S.; MAXIM, Bruce R. **Engenharia de software**: uma abordagem profissional. 9. ed. Porto Alegre: AMGH, 2021.

SONARSOURCE. **SonarQube Cloud documentation**. Disponível em: https://docs.sonarsource.com/sonarqube-cloud. Acesso em: 26 out. 2026.

SOMMERVILLE, Ian. **Engenharia de software**. 10. ed. São Paulo: Pearson, 2019.

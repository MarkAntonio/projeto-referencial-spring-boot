# Plano de estudos Full Stack Java 17, Spring Boot e Angular — 30 dias

**Carga:** 4 horas por dia (aprox. 120 horas). **Meta:** construir dois projetos pequenos, conseguir explicar decisões e fundamentos e ter material concreto para entrevistas. Este plano prioriza o que aparece no repositório e em vagas Java/Spring; não promete domínio de todo o ecossistema nem uma vaga em 30 dias. Se um tópico não estiver firme, estenda o plano em vez de avançar só para cumprir calendário.

## Diagnóstico do repositório

O projeto atual é uma API de reservas de salas, com Spring Boot 3.5, Java 17, Spring MVC, Bean Validation, Spring Data JPA, H2 e uma página HTML/JavaScript servida pelo próprio Spring. Não há Angular neste repositório.

Pontos reais para estudar no código:

- `ReservaController` recebe requisições e delega ao serviço; `ReservaService` contém regras de negócio; `ReservaRepository` usa métodos derivados do Spring Data.
- `CriarReservaRequest` é um `record`, validado com `@Valid`, `@NotBlank` e `@NotNull`. `Reserva` é uma entidade JPA mutável, diferente do DTO.
- `ReservaService` usa injeção por construtor e `@Transactional`; há regra de conflito de horários e tratamento centralizado em `ApiExceptionHandler`.
- Há um teste de serviço com Mockito para conflito de reserva e um teste que apenas carrega o contexto. Ainda faltam testes para os outros resultados/regras, testes de integração HTTP e cobertura da persistência. A aplicação usa H2 em memória e `ddl-auto=create-drop`; não há Angular, migrações, autenticação ou CI configurados.

Use isso como laboratório. Não tente “modernizar tudo” de uma vez: primeiro entenda e teste o que já existe. Ao revisar os testes, pense também em limites: por exemplo, dois pedidos concorrentes podem passar pela verificação de conflito antes de qualquer um gravar. Documente esse risco; não invente uma garantia de concorrência que o banco não oferece.

## Rotina diária de 4 horas

Use a mesma estrutura todos os dias; faça pausas curtas entre blocos.

1. **35 min — recuperação ativa:** sem consultar notas, escreva o que lembra do tópico e responda às perguntas do dia anterior.
2. **45 min — estudo focado:** documentação oficial ou uma aula curta, com uma pergunta concreta para responder. Evite maratonar vídeos.
3. **2 h — código:** implemente um passo pequeno do projeto, primeiro sem Copilot; rode os testes e investigue as falhas.
4. **40 min — explicar e registrar:** explique em voz alta ou por escrito o que mudou, por que, quais alternativas existem e o que ainda não sabe. Faça commit quando a unidade estiver coerente.

Se travar, consulte documentação, depure e peça ao Copilot uma explicação ou revisão localizada. Não aceite uma solução que não consiga reescrever e explicar sem assistência.

## Roteiro de 30 dias

Cada dia totaliza 4 horas conforme a rotina acima. O bloco de código é o principal; use o estudo e a revisão para preparar ou consolidar esse trabalho.

### Semana 1 — Java 17, leitura de código e testes

| Dia | Estudo e prática | Evidência do aprendizado |
|---|---|---|
| 1 | Rode o projeto e `./mvnw test`. Desenhe o caminho de um `POST /reservas`: JSON → controller → DTO/validação → service → repository → banco → resposta. Leia as classes citadas no diagnóstico. | Desenho simples das camadas e explicação de cada classe sem consultar o código. |
| 2 | Java: tipos, referências, `==` vs `equals`, `String`, `List`/`Map`, `Optional` e tratamento de exceções. Exercite com pequenos métodos de cálculo/validação relacionados a reservas. | Escreva exemplos e explique nulo, valor ausente e erro excepcional; evite usar `Optional` como campo de entidade/DTO sem motivo. |
| 3 | POO: encapsulamento, composição vs. herança, interfaces e polimorfismo. Refatore um exercício isolado de regra para depender de uma abstração apenas quando isso melhorar o desenho. | Mostre um caso em que composição é preferível e explique a interface escolhida. |
| 4 | Imutabilidade, `record`, classes, `enum`, princípios SOLID (ênfase em responsabilidade única e inversão de dependência). Compare `CriarReservaRequest` com a entidade `Reserva`. | Explique por que o DTO pode ser imutável e a entidade JPA geralmente tem ciclo de vida/mutabilidade próprios. |
| 5 | Testes unitários com JUnit 5 e Mockito: Arrange–Act–Assert, `@Mock`, `when`, `verify`, exceções e casos de borda. Leia `ReservaServiceTest`. | Adicione testes para fim antes/igual ao início, reserva aceita e comportamento de persistência esperado. |
| 6 | Java 17: streams e collections sem exagero, lambdas, `switch`/pattern matching conforme suportado pelo Java 17, `sealed` (conceito e limites da versão), concorrência básica: `Thread`, `ExecutorService`, `Future`, estado compartilhado. | Resolva exercícios pequenos; explique por que não criar threads manualmente por requisição e por que a regra de reserva não deve depender de estado mutável em memória. |
| 7 | Revisão semanal e refatoração segura. Rode os testes; releia as notas só depois de tentar recordar. | Grave uma explicação de 5 minutos: DI por construtor, diferença entre teste unitário e de integração, e regra de conflito. Anote lacunas para retomar. |

### Semana 2 — Spring, HTTP, persistência e testes do Projeto 1

**Projeto 1 — evoluir o sistema de reservas existente.** Mantenha-o pequeno e focado em backend: regras compreendidas, API coerente, testes úteis e documentação de execução. Não transforme este mês em uma migração tecnológica.

| Dia | Estudo e prática | Evidência do aprendizado |
|---|---|---|
| 8 | Spring Boot: IoC/DI, beans, component scan e injeção por construtor. Identifique `@SpringBootApplication`, `@RestController`, `@Service` e o bean do repositório. | Explique o que o Spring cria e injeta e por que evitar `new ReservaRepository(...)`/field injection. |
| 9 | HTTP e REST: métodos, status semânticos, validação, JSON, idempotência e contrato. Revise `POST`, `GET` e `DELETE` deste projeto; use chamadas HTTP manuais. | Tabela de endpoint, entrada, resposta, status e erros; explique por que criação retorna 201 e remoção 204. |
| 10 | Exceções e validação: `@Valid`, Bean Validation, `@RestControllerAdvice`, respostas de erro consistentes. Explore entradas inválidas e datas malformadas. | Acrescente ou ajuste testes para validação/erro e confirme status e corpo, não apenas a mensagem interna. |
| 11 | `@Transactional` a fundo: fronteira de unidade de trabalho, commit/rollback, propagação padrão, proxy do Spring, rollback padrão para `RuntimeException`/`Error`, limite de `readOnly`, self-invocation e escolha da camada de serviço. | Responda sem consulta: “o que acontece no método `criar` se ocorrer uma exceção depois de gravar?”; inclua ressalvas sobre configuração e tipo de exceção. |
| 12 | SQL relacional: tabelas, chaves, constraints, normalização, índices e transações. Inspecione as tabelas H2 e o schema gerado; escreva consultas SQL simples. | Descreva o modelo de `reservas`, uma constraint útil e qual consulta poderia se beneficiar de índice. |
| 13 | JPA: entidade vs DTO, ciclo de vida, `JpaRepository`, consultas derivadas, paginação, N+1, `open-in-view` e migrações. Compare `create-drop` com Flyway/Liquibase e identifique o que seria necessário antes de produção. | Explique o que o repositório gera, quando a transação ocorre e como evitar N+1 em um caso com relações. |
| 14 | Projeto 1 — fechar comportamento e testes: ampliar testes unitários de serviço (criar, listar, cancelar, inválido e conflito) e escrever pelo menos um teste de integração Spring para controller/HTTP e persistência. | `./mvnw test` passa; README explica como executar e quais cenários cobrem os testes. Faça uma retrospectiva do que ainda não cobre. |

### Semana 3 — Angular e integração ponta a ponta

**Projeto 2 — aplicação full stack pequena, de domínio diferente**, por exemplo um gestor de despesas pessoais. Spring Boot fornece API REST; Angular consome a API. Escopo do mês: CRUD e regras simples, sem autenticação real nem arquitetura distribuída.

| Dia | Estudo e prática | Evidência do aprendizado |
|---|---|---|
| 15 | Planeje o Projeto 2: usuários-alvo, 3–4 histórias, modelo, endpoints e critérios de aceite. Inicie API Spring Boot, configuração e persistência. | README com objetivo, modelo, endpoints e decisões; nenhum código gerado sem entender. |
| 16 | Implemente domínio, DTOs, validação, service/repository e erros da API. Pratique DI e transações conforme necessário. | Testes unitários para regra principal e entradas inválidas. |
| 17 | SQL e persistência: PostgreSQL (se disponível) ou H2 no MVP, perfis/configuração, variáveis externas e migração de schema. Entenda `EXPLAIN` em uma consulta simples. | Aplicação executa com configuração local clara; não comite credenciais. Registre a diferença entre schema de teste e produção. |
| 18 | TypeScript: tipos, interfaces, classes, funções, `async`/`await`, módulos e tratamento de erros. Crie projeto Angular e entenda componentes, templates e serviços. | Página Angular mínima com tipos de domínio explícitos e sem `any` desnecessário. |
| 19 | Angular: componentes, formulários, validação, injeção de dependência e `HttpClient`. Conecte a listagem à API; trate carregamento e falha. | Lista real obtida da API; explique o fluxo componente → serviço Angular → HTTP → controller. |
| 20 | Angular: formulário de criação/edição, navegação e atualização de estado após sucesso. Configure CORS apenas se frontend/backend estiverem em origens diferentes. | Criar e listar funciona pelo navegador; validação visível no cliente e repetida no servidor. |
| 21 | Revisão de integração. Inspecione requisições no navegador e logs do backend; corrija contrato e mensagens. | Demonstração de 3 minutos do fluxo completo, do formulário ao banco. Anote bugs sem esconder falhas com respostas vazias. |

### Semana 4 — qualidade, acabamento e preparação para entrevista

| Dia | Estudo e prática | Evidência do aprendizado |
|---|---|---|
| 22 | Projeto 2: concluir leitura, edição ou exclusão (escolha o conjunto essencial), estados vazios e erros de rede. | Fluxos principais utilizáveis; endpoints e telas documentados. |
| 23 | Testes backend do Projeto 2: unitários de regras; integração com contexto/banco para persistência e endpoint crítico. Use doubles onde isolam dependências, não para repetir detalhes internos. | Casos válidos, inválidos e de falha cobertos; sabe dizer o que cada teste prova e o que não prova. |
| 24 | Testes Angular: serviço HTTP e componente/formulário nos comportamentos críticos. Faça revisão manual de acessibilidade básica e consistência dos contratos JSON. | Pelo menos um teste por regra/fluxo principal; não teste detalhes visuais irrelevantes. |
| 25 | Qualidade: nomes, responsabilidades, duplicação, logs, configuração por profiles e documentação. Rode formatter/linter disponíveis; não introduza ferramenta nova sem necessidade. | Refatoração pequena acompanhada de testes; diferenças explicáveis. |
| 26 | Distribuídos e resiliência — só fundamentos: timeout, retry com backoff, idempotência, circuit breaker, webhooks, at-least-once/DLQ; quando usar monólito modular vs microserviços. | Desenhe um cenário de falha e explique trade-offs. Não adicione Kafka/RabbitMQ ou microserviços aos MVPs. |
| 27 | Revisão de banco/API: paginação e filtros, índices/`EXPLAIN`, transações e concorrência. Escolha um aprimoramento real do Projeto 1 ou 2 e implemente com teste. | Explique a consulta e impacto da mudança; registre limitações, inclusive corrida entre checagem e gravação se aplicável. |
| 28 | Revisão dos dois projetos: rode do zero usando apenas README, valide fluxos e testes. Verifique nomes, histórico e configuração sem segredos. | Repositórios apresentáveis, instruções reproduzíveis e uma lista honesta do que ainda falta. |
| 29 | Simulação de entrevista sem Copilot: 60–90 min de perguntas e respostas, depois corrija lacunas. Revise Java, Spring, testes, HTTP, SQL e Angular. | Grave resposta ou escreva respostas curtas; para cada uma, cite um exemplo real do seu código. |
| 30 | Demonstração final e revisão cumulativa. Explique arquitetura, uma regra, `@Transactional`, um teste unitário, um teste de integração, falhas e trade-offs de cada projeto. Planeje o próximo ciclo de 4 semanas a partir das lacunas. | Apresentação de 5 minutos por projeto e respostas sem leitura. Não afirme domínio de tópicos que só estudou teoricamente. |

## Como revisar e fixar

**Use um único caderno ou documento** (este Markdown, Word ou caderno físico); o meio importa menos que recuperar a informação da memória. Para cada conceito, registre em no máximo uma página:

- definição em suas palavras;
- quando usar e quando não usar;
- exemplo concreto neste repositório;
- uma pergunta de entrevista e sua resposta sem jargão;
- um erro que cometeu e como o diagnosticou.

Ao estudar um tópico, faça uma revisão no mesmo dia e retome após **1, 3, 7 e 14 dias**. Na revisão, feche as notas primeiro: escreva perguntas/respostas, desenhe o fluxo ou explique em voz alta. Só então confira e corrija em outra cor. Cartões de repetição espaçada são úteis para fatos curtos; não substituem programar, depurar e explicar decisões.

Mantenha também um **registro de bugs e dúvidas**: sintoma, hipótese, experimento, causa e correção. No fim de cada semana escolha três lacunas recorrentes para a semana seguinte. Não copie respostas longas de vídeo/Copilot para o caderno.

## Uso responsável do Copilot durante o mês

1. Antes de pedir código, descreva o problema, entradas/saídas, regra e teste esperado.
2. Tente implementar por conta própria por 20–30 minutos. Consulte a documentação oficial antes de aceitar uma resposta que não entenda.
3. Peça ajuda em escopo pequeno: explicação, pergunta-guia, revisão de um teste ou diagnóstico de erro — não “faça a aplicação inteira”.
4. Revise cada linha sugerida, execute os testes e procure um caso de borda. Se não consegue explicar o código, não o considere concluído.
5. Reimplemente a parte central sem assistência no dia seguinte e explique a decisão em voz alta.

## Perguntas que deve conseguir responder com exemplos do próprio código

- O que diferencia teste unitário, teste de integração e teste end-to-end? O que o mock isola e que risco existe ao mockar demais?
- Por que injetar dependências pelo construtor? O que `@Service` e `@RestController` fazem?
- O que `@Transactional` garante e o que não garante? Quando ocorre rollback? Por que self-invocation pode não passar pelo proxy?
- Qual a diferença entre DTO e entidade JPA? Por que usar `record` no request e não necessariamente na entidade?
- O que `@Valid` valida e onde ficam as regras de negócio? Como `@RestControllerAdvice` transforma exceções em respostas HTTP?
- Por que criar uma reserva retorna `201`, excluir retorna `204` e conflito pode retornar `409`? Quando uma operação é idempotente?
- Como uma consulta Spring Data é derivada do nome do método? O que é N+1 e como detectaria/evitaria?
- Qual diferença entre H2 em memória e PostgreSQL, e entre `create-drop` e migração versionada?
- Como a aplicação Angular chega ao backend e como cada lado trata erro/validação?

Se não souber, responda honestamente o que sabe, diga como investigaria e anote a lacuna. Em entrevistas, uma explicação simples e correta vale mais que repetir definições decoradas.

## Fora do escopo deste primeiro mês

Não tente aprender profundamente tudo ao mesmo tempo. Segurança completa (OAuth/JWT e autorização), deploy/cloud, Redis, MongoDB, Kafka/RabbitMQ, microserviços, observabilidade avançada e otimização de alta escala ficam para ciclos seguintes, depois de consolidar Java, Spring, SQL, testes e Angular. Estude esses assuntos em nível conceitual quando aparecerem, mas não os adicione aos dois projetos sem uma necessidade real.

## Critério de conclusão

Considere o mês produtivo se consegue executar os dois projetos do zero, navegar pelo código sem depender do Copilot, explicar as decisões e limitações, escrever/alterar testes para uma regra nova e investigar uma falha. Ter dois projetos maiores não é o objetivo; dois projetos pequenos que você realmente domina são mais valiosos que aplicações extensas geradas por IA.

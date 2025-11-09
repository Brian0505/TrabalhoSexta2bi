# Avaliação Prática - Questão 1: Análise de Risco

## 🏛️ Justificativa da Escolha: Padrão Strategy

O padrão **Strategy** foi escolhido por ser a solução ideal para o problema de algoritmos intercambiáveis.

1.  **Encapsulamento de Algoritmos:** O padrão permite definir uma "família" de algoritmos (neste caso, `VaRAlgorithm`, `ExpectedShortfallAlgorithm`, `StressTestingAlgorithm`), encapsular cada um em sua própria classe e torná-los intercambiáveis.
2.  **Inversão de Dependência (SOLID):** O padrão segue o Princípio da Inversão de Dependência (D do SOLID). A classe de alto nível (`RiskCalculator`) não depende mais das implementações de baixo nível (os algoritmos concretos), mas sim de uma abstração (`RiskAlgorithm`).
3.  **Princípio Aberto/Fechado (SOLID):** O `RiskCalculator` (Contexto) está "fechado" para modificação (não precisamos alterar seu código) mas "aberto" para extensão. Podemos adicionar um quarto ou quinto algoritmo de risco (ex: `MonteCarloAlgorithm`) apenas criando uma nova classe que implementa a interface `RiskAlgorithm`, sem tocar no código do `RiskCalculator`.
4.  **Atendimento aos Requisitos:**
    * **Intercambiável em tempo de execução:** O `RiskCalculator` possui um método `setStrategy()` que permite ao cliente trocar o algoritmo dinamicamente.
    * **Contexto Complexo:** Ao invés de passar múltiplos parâmetros, criamos um objeto `FinancialContext` que é passado para a estratégia.
    * **Decoupling:** O cliente (`FinanceSystem`) só conhece a abstração `RiskAlgorithm` e o contexto `RiskCalculator`, nunca os detalhes de implementação de cada cálculo.




# Avaliação Prática - Questão 2: Integração Bancária Legada

## 🏛️ Justificativa da Escolha: Padrão Adapter

O padrão **Adapter** (Adaptador) foi escolhido por ser a solução canônica para o problema apresentado: integrar duas interfaces incompatíveis.

O sistema moderno espera uma interface `ProcessadorTransacoes`, enquanto o sistema legado oferece uma `SistemaBancarioLegado` completamente diferente (outros métodos, outros tipos de dados).

1.  **Compatibilidade de Interface:** O Adapter (`LegadoBancarioAdapter`) implementa a interface que o cliente espera (`ProcessadorTransacoes`) e, internamente, "envolve" (usando **composição**) a classe que ele precisa adaptar (`SistemaBancarioLegado`).
2.  **Princípio da Responsabilidade Única (SOLID):** A classe adaptadora tem uma única e clara responsabilidade: traduzir dados. Ela traduz a chamada moderna `autorizar()` para a chamada legada `processarTransacao()`. O cliente não precisa saber dessa complexidade.
3.  **Princípio Aberto/Fechado (SOLID):** O sistema está "fechado" para modificação (não tocamos no código do cliente moderno nem no código do sistema legado) e "aberto" para extensão (criamos uma nova classe, o Adapter, para adicionar a funcionalidade).
4.  **Tradução Bidirecional:** O Adapter não apenas traduz a *ida* (requisição), mas também a *volta* (resposta), convertendo o `HashMap` de resposta do legado em um objeto `RespostaAutorizacao` limpo para o sistema moderno.
5.  **Tratamento de Incompatibilidade:** O Adapter lida com todas as incompatibilidades, como:
    * **Codificação de Moeda:** Traduz "BRL" para o inteiro `3`.
    * **Campos Obrigatórios:** Adiciona o campo `id_terminal`, que o legado exige, mas que o sistema moderno não fornece.



    # Avaliação Prática - Questão 3: Controle de Usina Nuclear

## 🏛️ Justificativa da Escolha: Padrão State

O padrão **State** foi escolhido por ser a solução exata para um objeto (`UsinaNuclear`) que muda seu comportamento com base em seu estado interno. A alternativa, um `switch` ou `if/else` monolítico dentro da classe `UsinaNuclear`, violaria o **Princípio da Responsabilidade Única** e o **Princípio Aberto/Fechado** (SOLID).

1.  **Princípio da Responsabilidade Única (SRP):** Cada estado (`OperacaoNormalState`, `AlertaAmareloState`, etc.) encapsula a lógica e as regras de transição que pertencem *apenas* a ele. A classe `UsinaNuclear` (o Contexto) não precisa saber dessas regras; sua única responsabilidade é manter o estado atual e os dados dos sensores (temperatura, etc.).
2.  **Princípio Aberto/Fechado (OCP):** O sistema está "aberto" para extensão (podemos adicionar novos estados, como `ALERTA_LARANJA`) e "fechado" para modificação (para adicionar um novo estado, não precisamos alterar o código de `OperacaoNormalState` ou `AlertaAmareloState`).
3.  **Transições Complexas e Seguras:** O padrão facilita a implementação de regras complexas (`EMERGENCIA` só pode vir de `ALERTA_VERMELHO`), pois a lógica de transição está distribuída. O estado `AlertaAmareloState` é o único que pode transitar para `AlertaVermelhoState`, e `AlertaVermelhoState` é o único que pode transitar para `EmergenciaState`, garantindo a regra de negócio.
4.  **Override de Estado (Manutenção):** O padrão acomoda elegantemente o requisito de "manutenção". O `ManutencaoState` age como um estado de *override*, "lembrando" o estado anterior. Ao sair da manutenção, ele restaura o estado prévio, um feito complexo de gerenciar sem esse padrão.



# Avaliação Prática - Questão 4: Validador de NF-e

## 🏛️ Justificativa da Escolha dos Padrões

Para este problema, foi utilizada uma arquitetura robusta que combina três padrões de projeto para atender a todos os requisitos complexos, seguindo os princípios SOLID.

1.  **Padrão Principal: Chain of Responsibility (Cadeia de Responsabilidade)**
    * Este é o padrão central. O problema descreve uma "cadeia" de "validadores". O padrão CoR é a solução exata para isso, permitindo que um objeto (`ValidationContext`) passe por uma série de manipuladores (`Validator`).
    * Ele atende ao **Princípio Aberto/Fechado (OCP)**: podemos adicionar novos validadores à cadeia (ex: `ValidadorDeTransporte`) sem modificar os validadores existentes.
    * Ele atende ao requisito de **validação condicional**: se um validador falhar e lançar uma exceção, a cadeia é interrompida, e os validadores 3 (Fiscais) e 5 (SEFAZ) nunca serão executados, conforme a regra.

2.  **Padrão de Suporte: Command (Comando)**
    * O requisito de **"rollback"** (desfazer) para o Validador 4 (Banco de Dados) transforma nossos validadores em mais do que simples manipuladores; eles se tornam comandos.
    * Nossa interface `Validator` implementa dois métodos: `validate()` (o `execute`) e `rollback()` (o `undo`).
    * À medida que a cadeia é executada com sucesso, cada validador é adicionado a uma pilha de "executados" no `ValidationContext`. Se um validador subsequente falhar, o cliente pode instruir o contexto a executar o `rollback()` em todos os validadores da pilha, garantindo a integridade transacional.

3.  **Padrão de Suporte: Decorator (Decorador) / Implementação com `ExecutorService`**
    * O requisito de **timeout individual** é uma responsabilidade ortogonal. Em vez de poluir cada validador com lógica de *multithreading*, essa lógica foi abstraída em uma classe `BaseValidator`.
    * O `BaseValidator` "decora" a chamada de validação (`executeValidation()`) com um `ExecutorService` e um `Future.get(timeout)`, aplicando a funcionalidade de timeout de forma transparente a todos os validadores, seguindo o **Princípio da Responsabilidade Única (SRP)**.

4.  **Objeto de Contexto (Context Object)**
    * Um objeto `ValidationContext` é passado pela cadeia. Ele é fundamental para os requisitos avançados, pois carrega o estado da validação, incluindo:
        * O documento a ser validado.
        * A contagem de falhas (para o **Circuit Breaker**).
        * A pilha de validadores executados (para o **Rollback**).
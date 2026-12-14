# Padrões de projeto — E1

## Singleton — gerador de identificadores de pedido

**Problema resolvido:** garantir uma sequência única de IDs de pedido durante a execução, mesmo quando vários componentes solicitam identificadores ao mesmo tempo.

**Participantes:** `src/main/java/com/mycompany/rangoja/pedido/GeradorIdPedido.java` implementa o Singleton clássico com construtor privado, campo estático inicializado de forma ansiosa e `getInstance()`. O contador `AtomicLong` torna o incremento concorrente seguro. `src/main/java/com/mycompany/rangoja/pedido/CriadorPedido.java` recebe a instância por injeção; `src/main/java/com/mycompany/rangoja/Main.java` obtém a instância uma vez e a passa aos criadores.

```mermaid
classDiagram
    class GeradorIdPedido {
        -GeradorIdPedido INSTANCIA
        -AtomicLong contador
        -GeradorIdPedido()
        +getInstance() GeradorIdPedido
        +gerarId() String
    }
    class Main
    class CriadorPedido
    Main --> GeradorIdPedido : obtém uma vez
    Main --> CriadorPedido : injeta dependência
    CriadorPedido --> GeradorIdPedido : usa
```

**Alternativa descartada:** criar geradores independentes em diferentes partes do sistema ou embutir a contagem em cada pedido, o que poderia repetir IDs. A configuração da plataforma não foi transformada em Singleton: ela é compartilhada por injeção explícita.

**Discussão crítica:** o Singleton introduz estado global, pode aumentar acoplamento e dificulta testes que dependem de reiniciar o contador ou isolar cenários. A inicialização eager e `AtomicLong` protegem, respectivamente, a criação da instância e a sequência sob concorrência. O domínio não chama `getInstance()` escondido: `Main` obtém a instância e a injeta, tornando a dependência visível nos construtores, embora a instância concreta não seja substituível. O gerador mantém estado entre testes na mesma JVM e não persiste IDs entre execuções; os testes validam formato e unicidade concorrente sem depender de um número inicial específico.

## Factory Method — criação de pedidos por canal

**Problema resolvido:** cada canal cria seu tipo de pedido e aplica suas regras sem concentrar a escolha em um `switch` ou em condicionais extensas.

**Participantes:** `src/main/java/com/mycompany/rangoja/pedido/CriadorPedido.java` declara o método de fábrica e coordena a criação. `CriadorPedidoAplicativo.java`, `CriadorPedidoBalcao.java` e `CriadorPedidoTelefone.java`, no mesmo diretório, criam, respectivamente, `PedidoAplicativo.java`, `PedidoBalcao.java` e `PedidoTelefone.java`. Os produtos especializam `Pedido.java` no mesmo diretório para permitir as formas de recebimento correspondentes e aplicar a taxa de atendimento telefônico quando aplicável.

```mermaid
classDiagram
    class CriadorPedido {
        +criarPedido(Restaurante, FormaRecebimento) Pedido
        #criarProduto(...) Pedido
    }
    class CriadorPedidoAplicativo
    class CriadorPedidoBalcao
    class CriadorPedidoTelefone
    class Pedido
    class PedidoAplicativo
    class PedidoBalcao
    class PedidoTelefone
    CriadorPedido <|-- CriadorPedidoAplicativo
    CriadorPedido <|-- CriadorPedidoBalcao
    CriadorPedido <|-- CriadorPedidoTelefone
    Pedido <|-- PedidoAplicativo
    Pedido <|-- PedidoBalcao
    Pedido <|-- PedidoTelefone
    CriadorPedidoAplicativo ..> PedidoAplicativo : cria
    CriadorPedidoBalcao ..> PedidoBalcao : cria
    CriadorPedidoTelefone ..> PedidoTelefone : cria
```

**Alternativa descartada:** uma fábrica central com `switch` sobre canal. Ela acumularia as regras de todos os canais num único ponto e exigiria editar esse seletor ao introduzir outro canal.

## Abstract Factory — famílias de pagamento

**Problema resolvido:** garantir que processador, gerador de comprovante e validador antifraude pertençam ao mesmo provedor, mantendo o serviço de pagamento independente das implementações concretas.

**Participantes:** `src/main/java/com/mycompany/rangoja/pagamento/FabricaPagamento.java` declara a criação dos três produtos abstratos. `PagFacilFactory.java` cria `PagFacilProcessador.java`, `PagFacilGeradorComprovante.java` e `PagFacilValidadorAntifraude.java`. `BancoDoValeFactory.java` cria `BancoDoValeProcessador.java`, `BancoDoValeGeradorComprovante.java` e `BancoDoValeValidadorAntifraude.java`. Essas classes e `ServicoPagamento.java` ficam no mesmo diretório; o serviço consome a fábrica abstrata, executa antifraude antes do processamento e solicita o comprovante somente após aprovação.

```mermaid
classDiagram
    class FabricaPagamento {
        <<interface>>
        +criarProcessador() ProcessadorPagamento
        +criarGeradorComprovante() GeradorComprovante
        +criarValidadorAntifraude() ValidadorAntifraude
    }
    class PagFacilFactory
    class BancoDoValeFactory
    class ServicoPagamento
    class ProcessadorPagamento
    class GeradorComprovante
    class ValidadorAntifraude
    class PagFacilProcessador
    class PagFacilGeradorComprovante
    class PagFacilValidadorAntifraude
    class BancoDoValeProcessador
    class BancoDoValeGeradorComprovante
    class BancoDoValeValidadorAntifraude
    FabricaPagamento <|.. PagFacilFactory
    FabricaPagamento <|.. BancoDoValeFactory
    ServicoPagamento --> FabricaPagamento : usa
    FabricaPagamento ..> ProcessadorPagamento : cria
    FabricaPagamento ..> GeradorComprovante : cria
    FabricaPagamento ..> ValidadorAntifraude : cria
    ProcessadorPagamento <|.. PagFacilProcessador
    GeradorComprovante <|.. PagFacilGeradorComprovante
    ValidadorAntifraude <|.. PagFacilValidadorAntifraude
    ProcessadorPagamento <|.. BancoDoValeProcessador
    GeradorComprovante <|.. BancoDoValeGeradorComprovante
    ValidadorAntifraude <|.. BancoDoValeValidadorAntifraude
    PagFacilFactory ..> PagFacilProcessador : cria
    PagFacilFactory ..> PagFacilGeradorComprovante : cria
    PagFacilFactory ..> PagFacilValidadorAntifraude : cria
    BancoDoValeFactory ..> BancoDoValeProcessador : cria
    BancoDoValeFactory ..> BancoDoValeGeradorComprovante : cria
    BancoDoValeFactory ..> BancoDoValeValidadorAntifraude : cria
```

**Alternativa descartada:** escolher cada componente separadamente ou usar uma fábrica com `switch` para selecionar todas as classes. Essas opções permitem combinações incompatíveis ou concentram a seleção e a criação num único fluxo condicional.

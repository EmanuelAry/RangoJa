# RangoJá — E1

Aplicação de console em Java 17 para demonstrar cadastro de restaurantes e cardápios, criação de pedidos por canal de venda e pagamento simulado com padrões criacionais.

## Integrantes

- Emanuel Ary de Oliveira

## Requisitos

- JDK 17 ou superior.
- Maven 3.8 ou superior para os comandos Maven abaixo.
- Não são usadas bibliotecas ou frameworks externos.

## Compilar e executar

Na raiz do projeto:

```bash
mvn package
java -cp target/classes com.mycompany.rangoja.Main
```

A demonstração preparada cadastra um restaurante e dois produtos, cria um pedido pelo aplicativo, calcula subtotal e taxas, realiza o pagamento simulado pelo Banco do Vale e exibe o resultado.

## Verificações

As verificações usam somente asserções da linguagem Java, sem JUnit ou outra biblioteca externa:

```bash
mvn test-compile
java -ea -cp target/classes:target/test-classes com.mycompany.rangoja.VerificacoesE1
```

## Funcionalidades da E1

- Cadastro em memória de restaurantes e itens de cardápio.
- Pedidos por aplicativo, balcão ou telefone; aplicativo e telefone permitem entrega ou retirada, enquanto balcão é somente retirada.
- Subtotal por quantidade e preço unitário preservado na linha do pedido.
- Taxa de serviço de 10% para todos os canais e taxa fixa adicional de R$ 5,00 para pedidos por telefone.
- Identificadores únicos `PED-000001`, `PED-000002` e assim por diante durante a execução.
- Pagamento simulado pelas famílias PagFácil ou Banco do Vale, com validação antifraude, processamento e comprovante compatíveis.
- Demonstração roteirizada em `Main`.

## Uso de inteligência artificial

Foi utilizada inteligência artificial generativa como apoio para planejamento e implementação. Com geração pontual de código, apenas por questao de falta de tempo. Todos os desenvolvimentos foram cuidadosamente análisados e tenho condição de explicar cada desenvolvimento e escolha tomada. 

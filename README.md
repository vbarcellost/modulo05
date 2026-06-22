# EBAC — Backend Java — Módulo 05

Resolução dos exercícios do módulo 05 sobre testes unitários e documentação de código.

## Conteúdo

- Implementação de uma calculadora com operações básicas;
- testes unitários da calculadora;
- tratamento da divisão por zero;
- implementação recursiva da sequência de Fibonacci;
- testes unitários da sequência de Fibonacci;
- documentação das classes e dos métodos com JavaDoc.

## Observação sobre os métodos da calculadora

O enunciado apresenta os métodos como `private`. Entretanto, eles foram declarados como `public` porque representam as operações oferecidas pela classe e precisam ser acessados diretamente pelos testes unitários. Testar métodos privados diretamente exigiria reflexão e deixaria os testes ligados aos detalhes internos da implementação.

## Como executar os testes

É necessário ter o Java 17 ou uma versão superior e o Maven instalados. Na pasta do projeto, execute:

```bash
mvn test
```

## Exercício 3 — Documentação de código

Eu conseguiria entender o código mesmo sem a documentação, pois os nomes da classe e dos métodos são claros e as operações realizadas são simples. Por exemplo, nomes como `adicionar`, `subtrair` e `dividir` já indicam o objetivo de cada método.

Mesmo assim, a documentação é útil para explicar comportamentos que podem não ser tão evidentes, como a exceção lançada durante uma divisão por zero e o fato de a divisão retornar somente a parte inteira do resultado. Neste caso, não seria necessário escrever uma documentação muito extensa, pois ela poderia apenas repetir informações que o próprio código já apresenta. O mais importante é utilizar nomes claros e documentar os detalhes relevantes.

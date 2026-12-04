# Exercícios de Java

Exercícios práticos desenvolvidos durante meus estudos, organizados conforme minha evolução na linguagem.

## 01 — Soma e comparação de valores

**Assunto:** variáveis e tipos primitivos

**Arquivo:** [`Ex01SomaComparacao.java`](Ex01SomaComparacao.java)


**Objetivo:**

Ler três valores informados pelo usuário (A, B e C), calcular a soma de A e B e verificar se o resultado é menor, maior ou igual a C.

**O que utilizei e por quê:**

- `double`: inicialmente utilizei `int`, mas percebi que o usuário poderia informar números decimais. Por isso, optei por `double`.
- `Scanner`: para receber os valores digitados pelo usuário.
- `nextDouble()`: para ler os valores como números decimais.
- Variável `soma`: para armazenar o resultado de A + B e reutilizá-lo nas comparações.
- Operadores relacionais (`<` e `>`): para comparar a soma com C.
- Estruturas condicionais (`if`, `else if` e `else`): para tratar as três possibilidades de comparação.

**Raciocínio lógico:**

1. Receber os valores de A, B e C.
2. Calcular a soma de A e B.
3. Comparar a soma com C.
4. Identificar se a soma é menor, maior ou igual a C.
5. Exibir a mensagem correspondente.

**Desafios e aprendizados:**

- Compreender a diferença entre `int` e `double` e escolher o tipo adequado para os dados de entrada.
- Entender que comparações escritas em ordens diferentes podem representar a mesma condição.
- Aprender a utilizar o `else` para tratar o caso restante após as condições anteriores.
- Reutilizar um único objeto `Scanner` para realizar diferentes leituras.
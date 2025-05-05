# Fundamentos da Programação Orientada a Objetos

Disciplina do curso de Análise e Desenvolvimento de Sistemas da PUCPR (2025/1). Simulador de financiamento imobiliário em Java.

## Como executar

```bash
cd src
javac *.java
java Main
```

## Atividade Somativa 1

Primeira versão: classe `Financiamento` com cálculo da parcela mensal e do total pago a partir do valor do imóvel, do prazo e da taxa de juros anual, e um `Main` que lê os dados do usuário.

## Atividade Somativa 2

Evolução do projeto com herança e persistência: subclasses `FinanciamentoCasa` e `FinanciamentoApartamento`, cada uma com sua regra de cálculo, e gravação e leitura dos financiamentos em arquivo (texto e objetos serializados). Os arquivos `financiamentos.txt` e `financiamentos.dat` são gerados ao executar o programa.

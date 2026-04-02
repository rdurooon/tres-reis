# Simulador de Probabilidade: Três Reis

## O Problema
> Considere um baralho padrão com 52 cartas, distribuídas em 4 naipes (13 cartas por naipe). Três cartas são retiradas aleatoriamente, sem reposição. Calcule a probabilidade de que as três cartas sejam reis.

## O Cálculo
A probabilidade teórica de retirar três Reis em sequência, sem reposição, pode ser calculada como:

P = (4/52) × (3/51) × (2/50)

P = 24 / 132600

Simplificando:

P = 1 / 5525

Em decimal:

P ≈ 0,000181

Convertendo para porcentagem:

**P ≈ 0,0181%**

## Como Funciona O Programa
O programa executa uma simulação repetitiva seguindo esta lógica:

1. **Criação do Baralho:** Um conjunto de 52 cartas é gerado no início de cada tentativa.
2. **Sorteio em Rodadas:** Em cada rodada, o sistema retira 3 cartas do baralho atual.
3. **Retirada sem Reposição:** Uma vez que uma carta é sorteada, ela é removida do baralho e não pode aparecer novamente na mesma tentativa.
4. **Verificação de Vitória:** O sistema analisa se as 3 cartas sorteadas são Reis. Se forem, o programa exibe uma mensagem de sucesso e encerra a execução.
5. **Verificação de Viabilidade (Reset):** Após cada rodada sem vitória, o sistema conta quantos Reis ainda restam no que sobrou do baralho. Se sobrarem menos de 3 Reis, torna-se impossível vencer com aquele baralho. Nesse caso, o baralho é descartado, uma nova tentativa é contabilizada e o baralho é reiniciado com 52 cartas.
6. **Repetição:** O processo se repete até que a condição de vitória seja atingida.
# FiapRide - Sistema de Mobilidade Urbana

Projeto incremental de POO. Nesta aula (Métodos e Comportamentos), os
objetos passaram a ter ações, não apenas atributos.

## Classe Passageiro
Representa um usuário do app de mobilidade. Guarda `nome`, `cpf` e `saldo`
(carteira digital).

Métodos:
- `adicionarSaldo(double valor)` — recarrega a carteira. Não aceita valor menor ou igual a zero.
- `pagarViagem(double custo)` — desconta o custo da viagem. Bloqueia custo inválido ou saldo insuficiente.

## Classe Monitor
Objeto próprio. Guarda `cor`, `material`, `polegadas`, `brilho` e `ligado`.

Métodos:
- `ligar()` — liga o monitor. Avisa se já estiver ligado.
- `ajustarBrilho(int novoBrilho)` — ajusta o brilho (0 a 100). Só funciona com o monitor ligado.

## Como executar
Rode a classe `SistemaPrincipal` (pasta `main`).
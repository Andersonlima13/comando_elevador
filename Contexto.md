# Contexto Atual do Projeto

## Objetivo

Este documento resume o estado atual da implementação da Central de Comando de Elevador do projeto PPS 20262.

O projeto utiliza Java, organização em pacotes e os padrões arquiteturais Singleton, State, Observer e Proxy.

## Estrutura atual

### Proxy

Fluxo obrigatório da aplicação:

```text
Usuario -> PainelComandos -> CentralComandos -> RequisitarElevador -> GaiolaElevador
```

- `Usuario` é um objeto cliente passivo.
- `Usuario` não chama diretamente a central ou a gaiola.
- `PainelComandos` concentra os comandos disponíveis ao usuário.
- `CentralComandos` funciona como proxy real da interação.
- `RequisitarElevador` define o serviço de requisições.
- `GaiolaElevador` é o serviço real implementado pela interface.

### Singleton

`RegrasElevador` concentra as regras comuns da aplicação.

Regras atualmente implementadas:

- validação de andares;
- limite padrão fixo em 15 andares;
- andares válidos entre 0 e 15;
- exceção para andares negativos ou superiores a 15;
- exceção para instâncias de gaiola com quantidade diferente de 15;
- prioridade básica por sentido de subida ou descida;
- validação de movimento com porta fechada;
- regra da porta aberta quando parado;
- regra da porta fechada ao iniciar deslocamento;
- regra da porta aberta ao chegar ao destino.

## GaiolaElevador

A gaiola possui:

- quantidade máxima fixa de 15 andares;
- andar inicial padrão 0;
- porta inicial aberta;
- estado inicial `ElevadorParado`;
- estados concretos de parado, subindo e descendo;
- método para selecionar diretamente um andar;
- chamada externa por direção;
- operação de abrir porta;
- operação de fechar porta;
- lista de observadores.

Todo elevador instanciado deve ser criado com 15 pavimentos. Quantidades diferentes, andar inicial negativo ou andar inicial maior que 15 lançam exceção a partir de `RegrasElevador`.

## CentralComandos

A central:

- recebe os comandos do painel;
- valida o andar;
- registra destinos internos;
- registra chamadas externas com direção;
- mantém uma lista de requisições;
- mantém histórico das interações;
- impede duplicação da mesma requisição pendente;
- delega operações válidas ao serviço real;
- remove da fila a requisição atendida.

## RequisitarElevador

A interface contém:

- `chamarElevador(int andar, DirecaoElevador direcao)`;
- `requisitarElevador(int andar)`;
- `abrirPorta()`;
- `fecharPorta()`.

O método por direção representa chamadas externas de subir ou descer.

O método por andar representa uma escolha direta da cabina.

## State

Estados disponíveis:

- `ElevadorParado`;
- `ElevadorSubindo`;
- `ElevadorDescendo`.

A `GaiolaElevador` mantém o estado atual e delega comportamentos aos estados concretos.

O movimento atual avança ou reduz o andar progressivamente até o destino solicitado e abre a porta ao chegar.

## Observer

`GaiolaElevador` atua como observável e `PainelNotificador` implementa `ObservadorElevador`.

A estrutura atual permite:

- registro de observadores;
- remoção de observadores;
- notificação após mudança de estado;
- notificação após mudança de andar;
- notificação após mudança de porta.

A implementação visual completa do painel ainda pode ser ampliada.

## Padrões aplicados

- Singleton: `RegrasElevador`.
- State: estados da `GaiolaElevador`.
- Observer: gaiola observável e painel notificador.
- Proxy: `PainelComandos` e `CentralComandos` protegendo o serviço real.

Padrões ainda não implementados completamente:

- Strategy: seleção configurável de FCFS, SSTF ou SCAN.

## Regras funcionais já iniciadas

- Requisito 1: inicialização no térreo, porta aberta e elevador parado.
- Requisitos 2 e 11: destinos internos e chamadas externas podem ser registrados.
- Requisitos 5, 7 e 8: regras básicas de porta estão centralizadas.
- Requisitos 12 a 15: parte da arquitetura existe, mas o escalonamento completo ainda não está implementado.

## Pontos pendentes

- Implementar os estados concretos completamente.
- Implementar estratégia de escalonamento FCFS, SSTF e SCAN.
- Permitir seleção da estratégia em tempo de execução.
- Completar atualização visual da fila no painel notificador.
- Implementar movimentação integrada entre fila central e estados.
- Implementar carregamento de dados por CSV ou cenário organizado.
- Completar requisitos 16 e novo padrão adicional.
- Atualizar README com execução final e especificação dos requisitos resolvidos.

## Restrições permanentes

- O usuário não acessa diretamente a central ou a gaiola.
- Toda requisição passa pelo painel e pela central.
- Toda validação de andar passa por `RegrasElevador`.
- Toda gaiola possui 15 andares, numerados de 0 a 15.
- Solicitação aceita não pode ser cancelada.
- A porta não pode permanecer aberta durante deslocamento.
- Ao chegar ao destino, a porta deve abrir.
- A gaiola não pode terminar com solicitações pendentes sem chegar ao estado parado.
- Métodos de domínio não devem imprimir diretamente no console.

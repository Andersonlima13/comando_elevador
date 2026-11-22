# Projeto Inicial — Sistema de Elevador

Estrutura inicial em Java, sem implementação operacional das regras de movimentação.

## Arquitetura de pastas

```text
src/main/java/br/com/elevador/
├── app/
│   └── Main.java                 # Instanciação do cenário para teste
├── apresentacao/
│   ├── Usuario.java
│   ├── PainelComandos.java       # Proxy das operações do usuário
│   └── PainelNotificador.java    # Observador do estado da gaiola
├── dominio/
│   ├── CentralComandos.java
│   ├── GaiolaElevador.java
│   ├── RegrasElevador.java       # Singleton
│   ├── RequisitarElevador.java
│   ├── RequisicaoElevador.java
│   └── DirecaoElevador.java
├── estado/
│   ├── EstadoElevador.java
│   ├── ElevadorParado.java
│   ├── ElevadorSubindo.java
│   └── ElevadorDescendo.java
└── observador/
    └── ObservadorElevador.java
```

## Responsabilidades

- `app`: ponto de entrada e composição dos objetos.
- `apresentacao`: entrada do usuário e notificação visual.
- `dominio`: central de comandos, fila de solicitações, gaiola e regras.
- `estado`: implementação inicial do padrão State.
- `observador`: contrato do padrão Observer.

## Padrões previstos

- **Singleton:** `RegrasElevador.getInstance()`.
- **State:** `EstadoElevador` e os três estados concretos.
- **Observer:** `GaiolaElevador` notifica `ObservadorElevador`.
- **Proxy:** `PainelComandos` intermediando o acesso à `CentralComandos`.

Os métodos marcados com `TODO` serão implementados nas próximas etapas.

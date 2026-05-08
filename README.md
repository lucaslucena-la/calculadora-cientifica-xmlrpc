# Calculadora Científica Distribuída com XML-RPC

Projeto de uma calculadora científica distribuída desenvolvida em Java utilizando XML-RPC para comunicação cliente-servidor.

A aplicação possui:

- Interface gráfica moderna em Swing
- Comunicação remota via XML-RPC
- Operações matemáticas básicas e científicas
- Histórico de operações
- Suporte ao teclado físico
- Tema visual estilo cyberpunk/dark mode

---

# Tecnologias Utilizadas

- Java
- Swing (Interface gráfica)
- Apache XML-RPC
- WSL/Linux
- Makefile

---

# Funcionalidades

## Operações Básicas

- Soma
- Subtração
- Multiplicação
- Divisão

## Operações Científicas

- Potência
- Raiz quadrada
- Seno
- Cosseno
- Tangente
- Logaritmo
- PI (π)

## Interface Gráfica

- Tema dark/cyberpunk
- Histórico de cálculos
- Teclado numérico
- Botões coloridos
- Visor estilo terminal

## Atalhos do Teclado

| Tecla | Função |
|---|---|
| Enter | Calcular |
| Backspace | Apagar |
| ESC | Limpar |
| + - * / | Operações |

---

# Dependências

Os seguintes arquivos `.jar` devem estar na raiz do projeto:

```bash
xmlrpc-client-3.0rc1.jar
xmlrpc-common-3.0rc1.jar
xmlrpc-server-3.0rc1.jar
ws-commons-util-1.0.1.jar
commons-logging-1.0.4.jar
```

---

# Compilação

```bash
make
```

ou:

```bash
make compile
```

---

# Executando o Servidor

```bash
make server
```

---

# Executando a Interface Gráfica

```bash
make gui
```

---

# Estrutura Geral do Sistema

## Servidor XML-RPC

Responsável por:

- Processar operações matemáticas
- Receber chamadas remotas
- Retornar resultados aos clientes

## Cliente RPC

Responsável por:

- Conectar ao servidor XML-RPC
- Enviar requisições remotas
- Receber resultados

## Interface Gráfica

Responsável por:

- Interação do usuário
- Captura de eventos
- Exibição de resultados
- Histórico de operações

---

# Comunicação Distribuída

O sistema utiliza arquitetura cliente-servidor.

Fluxo:

```text
GUI → Cliente XML-RPC → Servidor XML-RPC → Resultado
```

---

# Exemplo de Uso

```text
10 + 5 = 15
sin(90) = 1
√(25) = 5
```

---

# Possíveis Melhorias Futuras

- Persistência do histórico em arquivo
- Suporte a múltiplos clientes simultâneos
- Tema customizável
- Operações assíncronas
- Interface em JavaFX
- Deploy em rede local
- Sistema de autenticação
- Logs do servidor

---

# Autor

Projeto desenvolvido para fins acadêmicos na disciplina de Sistemas Distribuídos.
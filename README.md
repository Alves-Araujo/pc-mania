<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="./assets/banner-dark.svg">
    <img src="./assets/banner-light.svg" width="100%" alt="PC Mania">
  </picture>
</p>

<p align="center">
  <picture><source media="(prefers-color-scheme: dark)" srcset="https://img.shields.io/badge/Java-161B22?style=flat-square&logo=openjdk&logoColor=E6EDF3"><img src="https://img.shields.io/badge/Java-EFF2F5?style=flat-square&logo=openjdk&logoColor=1F2328" height="22" alt="Java"></picture>
  <picture><source media="(prefers-color-scheme: dark)" srcset="https://img.shields.io/badge/Orientação_a_Objetos-161B22?style=flat-square"><img src="https://img.shields.io/badge/Orientação_a_Objetos-EFF2F5?style=flat-square" height="22" alt="POO"></picture>
</p>

Aplicação de console que simula a loja **PC Mania** durante uma promoção de fim de estoque. O cliente escolhe entre três combos de computador, monta um carrinho de tamanho livre e recebe o resumo da compra ao finalizar.

Projeto da disciplina de **Programação Orientada a Objetos** — Engenharia de Computação, Inatel.

---

## O que o sistema faz

- **Três promoções montadas**, cada uma com marca, sistema operacional, configuração de hardware e um brinde:
  - Apple — macOS Sequoia (64 bits) + pendrive de 16 GB
  - Samsung — Windows 8 (64 bits) + pendrive de 32 GB
  - Dell — Windows 10 (64 bits) + HD externo de 1 TB
- **Carrinho sem limite de itens** — o cliente compra quantas máquinas quiser
- **Resumo da compra** ao final, listando cada computador adquirido, a configuração completa e o valor total
- **Status do pedido** processado ao encerrar

---

## Modelagem

O núcleo do projeto é a decisão de montar `Computador` **por composição**, e não por herança:

```
Computador
├── SistemaOperacional      (nome, tipo)
├── HardwareBasico[]        (processador, memória RAM, HD)
└── MemoriaUSB              (opcional — pode vir nula)

Cliente
└── Computador[]            (carrinho, cresce sob demanda)
```

Um computador **tem um** sistema operacional e **tem** peças de hardware — não **é um** deles. Por isso composição, que é o que permite trocar uma peça sem mexer na hierarquia de classes.

Organização em pacotes por responsabilidade:

```
src/
├── informacoes/produtos/     # as peças: hardware, SO, memória USB
├── pc/mania/                 # o produto montado e o ponto de entrada
└── sistema/cliente/pedido/   # cliente, carrinho e processamento
```

---

## Conceitos aplicados

**Encapsulamento** — todos os atributos são privados, com acesso apenas por getters. Nenhuma classe alcança o estado interno de outra.

**Composição** — `Computador` é construído a partir de outros objetos, e `Cliente` a partir de computadores.

**Array dinâmico sem biblioteca** — a disciplina proibia `ArrayList`. O carrinho começa pequeno e, quando lota, `addComputador` cria um array maior, copia o conteúdo e substitui o antigo. É a lógica interna de uma lista dinâmica, implementada à mão.

**Instância nova por objeto** — cada computador comprado recebe seu próprio `new SistemaOperacional(...)`. Reaproveitar a mesma referência faria todos compartilharem o mesmo objeto em memória, e alterar um alteraria todos.

**Objeto opcional** — `MemoriaUSB` pode ser nula, e o código trata essa ausência sem quebrar.

---

## Como executar

Precisa apenas do **JDK** instalado. Sem dependências externas.

```bash
git clone https://github.com/Alves-Araujo/pc-mania.git
cd pc-mania
```

Compile as classes para a pasta `out`:

```bash
javac -d out $(find src -name "*.java")
```

Execute:

```bash
java -cp out pc.mania.Main
```

Pela IDE, basta abrir a pasta como projeto Java e rodar `Main`.

---

## Uso de inteligência artificial

A disciplina exigia registrar as consultas feitas a ferramentas de IA durante o desenvolvimento. O registro completo — perguntas, respostas e links das conversas — está em **[DECLARACAO-IA.md](DECLARACAO-IA.md)**.

---

## Autor

**André Alves Araújo** — Engenharia de Computação, Inatel

<a href="https://www.linkedin.com/in/andr%C3%A9-alves-ara%C3%BAjo-589423311">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="./assets/btn-linkedin-dark.svg">
    <img src="./assets/btn-linkedin-light.svg" height="40" alt="LinkedIn">
  </picture>
</a>

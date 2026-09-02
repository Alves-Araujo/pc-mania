# 🤖 Declaração de uso de IA

Registro das consultas feitas a ferramentas de inteligência artificial durante o
desenvolvimento do **PC Mania**, conforme exigido pela disciplina de Programação
Orientada a Objetos.

O código final foi escrito e compreendido por mim. As consultas abaixo estão
reproduzidas na íntegra, com as perguntas como foram enviadas e as respostas como
foram recebidas.

**André Alves Araújo** — Engenharia de Computação, Inatel

---

### Pergunta enviada, usando Gemini 3: 
Como fazer para não precisar deixar um limite de itens no carrinho nessa parte do meu código, estou tendo dificuldade pq o array está lotando, aí uma alternativa foi ter colocado um limite, mas no exercício meu professor não pede isso:

```
public Cliente(String nome, String cpf) {
    this.nome = nome;
    this.cpf = cpf;
    // Defini o limite aqui, por exemplo, 10 computadores no carrinho
    this.computadores = new Computador[10];
} 
```

Lembrando que: Não é permitido a utilização de bibliotecas prontas (exemplo: ArrayList)

Na minha main, está assim: 

```
// Percorrendo o carrinho do cliente e exibindo as configurações
for (int i = 0; i < cliente.getComputadores().length; i++) {
    if (cliente.getComputadores()[i] != null) {
        cliente.getComputadores()[i].mostraPCConfigs();
    }
}
```

### Resposta recebida: 
Para deixar o carrinho com capacidade "infinita" (dinâmica) e sem um limite fixo de 10 posições, você tem um desafio: você proíbe explicitamente o uso de bibliotecas prontas como ArrayList ("Não é permitido a utilização de bibliotecas prontas (exemplo: ArrayList)").

Portanto, para resolver isso seguindo as regras impostas, você precisa implementar uma lógica de redimensionamento manual do array.

Aqui está o que você precisa mudar na classe Cliente:

1. Alteração na Classe Cliente
Você deve modificar o método addComputador. A ideia é: se o array estiver cheio, você cria um novo array maior, copia os dados do antigo para o novo e então adiciona o item.

```
public void addComputador(Computador c) {
    boolean adicionado = false;

    // Tenta adicionar no espaço vazio existente
    for (int i = 0; i < computadores.length; i++) {
        if (computadores[i] == null) {
            computadores[i] = c;
            adicionado = true;
            break;
        }
    }

    // Se percorreu tudo e não achou espaço (array cheio), vamos expandir
    if (!adicionado) {
        // Cria um novo array com o dobro do tamanho (ou tamanho atual + 1)
        Computador[] novoArray = new Computador[computadores.length + 1];
        
        // Copia todos os computadores do array antigo para o novo
        for (int i = 0; i < computadores.length; i++) {
            novoArray[i] = computadores[i];
        }
        
        // Adiciona o novo computador na última posição
        novoArray[computadores.length] = c;
        
        // Substitui o array antigo pelo novo
        this.computadores = novoArray;
    }
}
```


Como agora o seu método addComputador consegue lidar com o crescimento do array, você pode inicializar o carrinho com um tamanho menor (até mesmo zero ou um), economizando memória inicial.

```
public Cliente(String nome, String cpf) {
    this.nome = nome;
    this.cpf = cpf;
    // Começa pequeno, pois o método addComputador vai expandi-lo conforme o necessário
    this.computadores = new Computador[1]; 
}
```


Por que fazer assim?
1. Respeita as Regras: Você não usou ArrayList, usou apenas lógica de algoritmos e arrays puros (conforme as aulas 03 e 05).
2. Dinâmico: Para o usuário, o carrinho agora parece "infinito", pois sempre que ele lotar, o código cria mais espaço automaticamente.
3. Encapsulamento: Você só precisou mexer na classe Cliente. A sua Main e a classe Computador continuam funcionando exatamente do mesmo jeito.

Para deixar o carrinho "infinito", a alteração na Main não foi na lógica de criação dos objetos, mas sim na forma como lidamos com a exibição dos resultados e na retirada de avisos de limite, já que agora o array se ajusta sozinho.
Aqui está a comparação exata:
1. No Resumo da Compra (Exibição)
No original, você usava um for tradicional com índice. Na versão corrigida, usei um For-Each, que é mais limpo e lida melhor com arrays que mudam de tamanho.
Original:
Java
```
// Percorrendo o carrinho do cliente e exibindo as configurações
for (int i = 0; i < cliente.getComputadores().length; i++) {
    if (cliente.getComputadores()[i] != null) {
        cliente.getComputadores()[i].mostraPCConfigs();
    }
}
```
O que eu fiz (Versão Corrigida):
Java
```
// O loop agora percorre o array que cresceu dinamicamente de forma mais elegante
for (Computador pc : cliente.getComputadores()) {
    if (pc != null) {
        pc.mostraPCConfigs();
    }
}
```
---

### Pergunta enviada, usando Gemini 3:
Eu poderia criar um SistemaOperacional soApple = new ... antes do menu, e só ir usando ele dentro do case quantas vezes o cliente quisesse comprar?

### Resposta recebida: 
NÃO! Se você cria o objeto uma única vez e passa ele para 5 computadores diferentes, os 5 computadores vão compartilhar a mesma referência de memória daquele sistema operacional. Se no futuro um método alterar o SO de um computador, o SO de todos os outros vai mudar junto sem você querer. Ao dar o new dentro do case, você garante que cada PC comprado ganhe peças físicas novas e exclusivas na memória.

---

### Sobre getters com GPT GPT-5.3:
https://chatgpt.com/share/69d51be9-4d94-83e9-9063-c150d947224e

---

### Sobre Construtores com GPT GPT-5.3:
https://chatgpt.com/share/69d51bbf-5c70-83e9-a704-3daba3a06656

---

#### Além dessas perguntas, apenas pedi para o Gemini me ajudar a fazer alguns Sout's bonitinhos, como o bem-vindo entre outros.

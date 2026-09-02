package sistema.cliente.pedido;

import pc.mania.Computador;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador[] computadores; // Array que vai crescer dinamicamente

    // Construtor modificado
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        // Inicializamos com 1 posição; o metodo addComputador cuidará do crescimento
        this.computadores = new Computador[1];
    }

    // Metodo para calcular o total (permanece igual, pq percorre o array atualizado)
    public float calculaTotalCompra() {
        float total = 0;
        for (int i = 0; i < computadores.length; i++) {
            if (computadores[i] != null) {
                total += computadores[i].getPreco();
            }
        }
        return total;
    }

    // METODO CORRIGIDO: Agora o carrinho é "infinito" -> Ia me ajudou aqui, professor!
    public void addComputador(Computador c) {
        boolean vagaEncontrada = false;

        // 1. Tenta encontrar um espaço nulo no array atual
        for (int i = 0; i < computadores.length; i++) {
            if (computadores[i] == null) {
                computadores[i] = c;
                vagaEncontrada = true;
                break;
            }
        }

        // 2. Se não encontrou vaga, o array está cheio. Precisamos expandir.
        if (!vagaEncontrada) {
            // Cria um novo array com uma posição a mais que o anterior
            Computador[] novoCarrinho = new Computador[computadores.length + 1];

            // Copia todos os itens do array antigo para o novo
            for (int i = 0; i < computadores.length; i++) {
                novoCarrinho[i] = computadores[i];
            }

            // Adiciona o novo computador na última posição recém-criada
            novoCarrinho[computadores.length] = c;

            // Substitui o array antigo pelo novo array expandido
            this.computadores = novoCarrinho;
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public Computador[] getComputadores() {
        return computadores;
    }
}
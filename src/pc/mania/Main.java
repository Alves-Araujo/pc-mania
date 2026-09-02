package pc.mania;

import informacoes.produtos.HardwareBasico;
import informacoes.produtos.MemoriaUSB;
import informacoes.produtos.SistemaOperacional;
import sistema.cliente.pedido.Cliente;
import sistema.cliente.pedido.ProcessarPedido;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Fazendo um print "bonitinho"
        System.out.println("╔═══════════════════════╗");
        System.out.println("║ Bem-vindo a PC Mania! ║");
        System.out.println("╚═══════════════════════╝");

        // Entrada de dados
        System.out.print("Digite o seu nome: ");
        String nome = entrada.nextLine();
        System.out.print("Digite o seu CPF: ");
        String cpf = entrada.nextLine();

        // Sendo gentil e dando boas vindas aos nossos clientes
        System.out.print("\nSeja bem-vindo(a) " + nome + "!");

        // Declarando um novo cliente
        Cliente cliente = new Cliente(nome, cpf);

        // Apenas pulando uma linha para ficar mais visual
        System.out.println("\n");

        int opcao;
        int qtdComprada = 0; // Contador de computadores comprados

        do {
            // Menu de opções
            System.out.println("\n+-----------------------+");
            System.out.println("|   MENU DE PROMOÇÕES   |");
            System.out.println("+-----------------------+");

            // Detalhes da Promoção 1
            System.out.println("------------------------------------------------------------------");
            System.out.println("\n1 - Promoção 1 (Apple)");
            System.out.println("    Configuração: Pentium Core i3 (2200 Mhz), 8Gb RAM, 500Gb HD");
            System.out.println("    SO: macOS Sequoia (64 bits) | Brinde: Pendrive 16Gb");
            System.out.println("    Preço: R$ " + 2148);

            // Detalhes da Promoção 2
            System.out.println("\n2 - Promoção 2 (Samsung)");
            System.out.println("    Configuração: Pentium Core i5 (3370 Mhz), 16Gb RAM, 1Tb HD");
            System.out.println("    SO: Windows 8 (64 bits) | Brinde: Pendrive 32Gb");
            System.out.println("    Preço: R$ " + (2148 + 1234));

            // Detalhes da Promoção 3
            System.out.println("\n3 - Promoção 3 (Dell)");
            System.out.println("    Configuração: Pentium Core i7 (4500 Mhz), 32Gb RAM, 2Tb HD");
            System.out.println("    SO: Windows 10 (64 bits) | Brinde: HD Externo 1Tb");
            System.out.println("    Preço: R$ " + (2148 + 5678));
            System.out.println("------------------------------------------------------------------");

            // Menuzinho de seleções
            System.out.println("┌────────────────────────────┐");
            System.out.println("│ Selecione entre [1] a [3]  │");
            System.out.println("├────────────────────────────┤");
            System.out.println("│ [0] Finalizar Compra       │");
            System.out.println("└────────────────────────────┘");
            System.out.print("➤ Digite sua escolha: ");

            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    // Construindo (instanciando) cada parte individual do computador 1 e guardando essas peças em variáveis
                    SistemaOperacional so1 = new SistemaOperacional("macOS Sequoia", 64);
                    HardwareBasico proc1 = new HardwareBasico("Pentium Core i3", 2200);
                    HardwareBasico ram1 = new HardwareBasico("Memória RAM", 8);
                    HardwareBasico hd1 = new HardwareBasico("HD", 500);
                    Computador pc1 = new Computador("Apple", 2148, so1, proc1, ram1, hd1);

                    // Instancia uma nova MemoriaUSB e associa ao objeto pc1
                    MemoriaUSB pen1 = new MemoriaUSB("Pendrive", 16);
                    pc1.addMemoriaUSB(pen1);

                    // Associa o objeto Computador (pc1) ao objeto Cliente
                    cliente.addComputador(pc1);
                    qtdComprada++; // Incrementa o contador
                    System.out.println("-> Computador Apple adicionado ao carrinho!");
                    break;

                case 2:
                    // Construindo (instanciando) cada parte individual do computador 2 e guardando essas peças em variáveis
                    SistemaOperacional so2 = new SistemaOperacional("Windows 8", 64);
                    HardwareBasico proc2 = new HardwareBasico("Pentium Core i5", 3370);
                    HardwareBasico ram2 = new HardwareBasico("Memória RAM", 16);
                    HardwareBasico hd2 = new HardwareBasico("HD", 1000);
                    Computador pc2 = new Computador("Samsung", 2148 + 1234, so2, proc2, ram2, hd2);

                    // Instancia uma nova MemoriaUSB e associa ao objeto pc2
                    MemoriaUSB pen2 = new MemoriaUSB("Pendrive", 32);
                    pc2.addMemoriaUSB(pen2);

                    // Associa o objeto Computador (pc2) ao objeto Cliente
                    cliente.addComputador(pc2);
                    qtdComprada++; // Incrementa o contador
                    System.out.println("-> Computador Samsung adicionado ao carrinho!");
                    break;

                case 3:
                    // Construindo (instanciando) cada parte individual do computador 3 e guardando essas peças em variáveis
                    SistemaOperacional so3 = new SistemaOperacional("Windows 10", 64);
                    HardwareBasico proc3 = new HardwareBasico("Pentium Core i7", 4500);
                    HardwareBasico ram3 = new HardwareBasico("Memória RAM", 32);
                    HardwareBasico hd3 = new HardwareBasico("HD", 2000);
                    Computador pc3 = new Computador("Dell", 2148 + 5678, so3, proc3, ram3, hd3);

                    // Instancia uma nova MemoriaUSB e associa ao objeto pc3
                    MemoriaUSB ext3 = new MemoriaUSB("HD Externo", 1000);
                    pc3.addMemoriaUSB(ext3);

                    // Associa o objeto Computador (pc3) ao objeto Cliente
                    cliente.addComputador(pc3);
                    qtdComprada++; // Incrementa o contador
                    System.out.println("-> Computador Dell adicionado ao carrinho!");
                    break;

                case 0:
                    // Verificando a regra de multiplicidade 2..*
                    if (qtdComprada < 2) {
                        System.out.println("\n[ATENÇÃO] A política da loja exige a compra de no MÍNIMO 2 computadores!");
                        System.out.println("Atualmente você tem " + qtdComprada + " item(ns) no carrinho. Continue comprando.");
                        opcao = -1; // Altera a opção para não quebrar o laço (while opcao != 0)
                    } else {
                        System.out.println("A finalizar a compra...");
                    }
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        // Exibindo o resumo da compra
        System.out.println("\n===================================");
        System.out.println("          RESUMO DA COMPRA         ");
        System.out.println("===================================");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("\n--- Computadores Adquiridos ---");

        // O loop agora percorre o array que cresceu dinamicamente de forma mais elegante --> Ia me ajudou aqui, professor!
        for (Computador pc : cliente.getComputadores()) {
            if (pc != null) {
                pc.mostraPCConfigs();
            }
        }

        // Exibe o valor total da compra
        System.out.println("\nTotal da compra: R$ " + cliente.calculaTotalCompra());

        // Mostra o status do pedido ("Enviado")
        System.out.println("\nStatus do Pedido:");
        ProcessarPedido.processar(cliente.getComputadores());

        entrada.close();
    }
}
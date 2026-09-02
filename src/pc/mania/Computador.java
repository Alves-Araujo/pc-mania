package pc.mania;

import informacoes.produtos.HardwareBasico;
import informacoes.produtos.MemoriaUSB;
import informacoes.produtos.SistemaOperacional;

public class Computador {
    private String marca;
    private float preco;
    private SistemaOperacional so;
    private HardwareBasico[] hb; // Array para guardar Processador, RAM e HD
    private MemoriaUSB musb; // Opcional, pode vir nulo

    // Construtor para montar o Computador
    public Computador(String marca, float preco, SistemaOperacional so, HardwareBasico proc, HardwareBasico ram, HardwareBasico hd) {
        this.marca = marca;
        this.preco = preco;
        this.so = so;

        // Inicializando o array com 3 posições e guardando as peças nele
        this.hb = new HardwareBasico[3];
        this.hb[0] = proc;
        this.hb[1] = ram;
        this.hb[2] = hd;
    }

    // Metodo que o diagrama tá pedindo para mostrar as configurações
    public void mostraPCConfigs() {
        System.out.println("--- Configurações do Computador ---");
        System.out.println("Marca: " + marca);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Sistema Operacional: " + so.getNome() + " (" + so.getTipo() + " bits)");
        System.out.println("Hardware Básico:");

        // Varrendo o array para imprimir os hardwares
        for (int i = 0; i < hb.length; i++) {
            if (hb[i] != null) {
                System.out.println("- " + hb[i].getNome() + ": " + hb[i].getCapacidade() + " (Mhz/Gb)");
            }
        }

        // Só imprime o pendrive/HD externo se ele existir
        if (musb != null) {
            System.out.println("Acompanha: " + musb.getNome() + " de " + musb.getCapacidade() + "Gb");
        }
        System.out.println("-----------------------------------");
    }

    // Metodo para adicionar a memória USB depois (Agregação)
    public void addMemoriaUSB(MemoriaUSB musb) {
        this.musb = musb;
    }

    // Apenas o getter do preço, pois vou precisar dele para calcular o total da compra depois
    public float getPreco() {
        return preco;
    }
}

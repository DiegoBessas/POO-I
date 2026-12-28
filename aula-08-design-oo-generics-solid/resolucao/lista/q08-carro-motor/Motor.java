// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 8).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Motor: componente que só faz sentido dentro de um Carro
class Motor {
    private int potenciaCv;
    private boolean ligado;

    // Construtor com visibilidade padrão (package-private): só classes do mesmo pacote criam Motor
    // Reforça que Motor não deve ser instanciado livremente fora do contexto de um Carro
    Motor(int potenciaCv) {
        this.potenciaCv = potenciaCv;
        this.ligado     = false;
    }

    void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("Motor de " + potenciaCv + "cv ligado.");
        } else {
            System.out.println("Motor já está ligado.");
        }
    }

    void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println("Motor desligado.");
        } else {
            System.out.println("Motor já está desligado.");
        }
    }

    boolean isLigado() { return ligado; }
}

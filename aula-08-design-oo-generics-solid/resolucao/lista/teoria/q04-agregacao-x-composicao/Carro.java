// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 4).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

class Carro {
    private String modelo;
    // Motor é criado pelo próprio Carro — ciclo de vida dependente
    private Motor motor;

    public Carro(String modelo, int potencia) {
        this.modelo = modelo;
        this.motor = new Motor(potencia); // Carro controla a criação e destruição do Motor
    }

    public void ligar() { motor.ligar(); }
}

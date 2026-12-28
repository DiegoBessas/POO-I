// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 8).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Carro: cria e gerencia o Motor — relação de composição
class Carro {
    private String modelo;
    private String cor;
    private Motor  motor; // composição: Motor é criado pelo Carro, não recebido externamente

    public Carro(String modelo, String cor, int potenciaCv) {
        this.modelo = modelo;
        this.cor    = cor;
        this.motor  = new Motor(potenciaCv); // Motor nasce com o Carro
    }

    // Delegação: Carro delega a ação ligar() ao Motor
    public void ligar() {
        System.out.println("Ligando o " + modelo + "...");
        motor.ligar(); // delegação pura
    }

    public void desligar() {
        System.out.println("Desligando o " + modelo + "...");
        motor.desligar();
    }

    @Override
    public String toString() {
        return modelo + " (" + cor + ") - Motor " + (motor.isLigado() ? "ligado" : "desligado");
    }
}

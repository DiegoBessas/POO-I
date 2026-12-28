// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 4).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ✅ COMPOSIÇÃO: Motor não existe sem Carro
class Motor {
    private int potencia;
    public Motor(int potencia) { this.potencia = potencia; }
    public void ligar() { System.out.println("Motor ligado com " + potencia + "cv"); }
}

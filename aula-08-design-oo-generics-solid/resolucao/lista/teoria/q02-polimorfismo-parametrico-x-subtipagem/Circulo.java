// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 2).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

class Circulo extends Forma {
    private double raio;
    public Circulo(double raio) { this.raio = raio; }
    @Override
    public double calcularArea() { return Math.PI * raio * raio; }
}

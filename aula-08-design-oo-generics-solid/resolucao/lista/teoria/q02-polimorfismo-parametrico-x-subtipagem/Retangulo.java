// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 2).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

class Retangulo extends Forma {
    private double largura, altura;
    public Retangulo(double l, double a) { this.largura = l; this.altura = a; }
    @Override
    public double calcularArea() { return largura * altura; }
}

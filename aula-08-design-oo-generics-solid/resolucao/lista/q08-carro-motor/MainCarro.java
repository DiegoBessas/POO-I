// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 8).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Demonstração
public class MainCarro {
    public static void main(String[] args) {
        Carro carro = new Carro("Civic", "Prata", 150);
        System.out.println(carro);
        carro.ligar();
        System.out.println(carro);
        carro.ligar(); // tenta ligar novamente
        carro.desligar();
    }
}

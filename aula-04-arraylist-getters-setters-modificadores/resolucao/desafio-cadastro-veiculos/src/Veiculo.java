// Origem: AULA-4-resumo-de-estudo.docx, seção 4 (Resolução do enunciado: Cadastro de Veículos).
// Ajuste feito na organização do repositório: somente as linhas de import (no resumo os imports aparecem agrupados
// num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
public class Veiculo {
    private String marca;
    private double preco;

    public Veiculo(String marca, double preco) {
        this.marca = marca;
        setPreco(preco); // Usa o setter para garantir validação já no nascimento
    }

    public String getMarca() {
        return marca;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            this.preco = 0.0; // Valor padrão em caso de erro
        }
    }

    @Override
    public String toString() {
        return "Marca: " + marca + " | Valor: R$ " + String.format("%.2f", preco);
    }
}

public class Pessoa {
    // 1. Atributos (Precisamos declarar o tipo!)
    // String = Texto, int = Inteiro, double = Decimal
    String nome;
    int idade;
    double peso;
    double altura;

    // 2. Método Construtor (Mesmo nome da classe, sem 'def')
    public Pessoa(String nome, int idade, double peso, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }

    // 3. Métodos (Precisamos dizer o que o método retorna)
    // 'void' significa que o método faz uma ação e não retorna nenhum valor
    
    public void envelhecer() {
        if (this.idade < 21) {
            this.crescer(0.5); // Chama o método crescer desta classe
        }
        this.idade++; // '++' é um atalho para somar 1 (idade = idade + 1)
    }

    public void engordar(double quilos) {
        this.peso += quilos;
    }

    public void emagrecer(double quilos) {
        this.peso -= quilos;
    }

    public void crescer(double centimetros) {
        this.altura += centimetros;
    }
    
    // Método main para testar (O Java precisa disso para rodar)
    public static void main(String[] args) {
        // Instanciando o objeto (necessário usar 'new')
        Pessoa p1 = new Pessoa("João", 19, 70.0, 170.0);
        
        System.out.println("Idade: " + p1.idade + " - Altura: " + p1.altura);
        
        p1.envelhecer(); // Vai para 20
        System.out.println("Idade: " + p1.idade + " - Altura: " + p1.altura);
        
        p1.envelhecer(); // Vai para 21
        System.out.println("Idade: " + p1.idade + " - Altura: " + p1.altura);
    }
}
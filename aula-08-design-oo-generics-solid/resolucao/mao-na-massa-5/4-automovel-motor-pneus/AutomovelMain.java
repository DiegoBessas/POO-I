/**
 * Exercício 4 - Mão na Massa 5 | POO I - FANS
 *
 * ============================================================
 *  CLASSE: Pneu
 * ============================================================
 *
 * Representa um pneu com marca e pressão do ar.
 *
 * Para compilar e executar (dentro da pasta exercicio4/):
 *   javac AutomovelMain.java
 *   java AutomovelMain
 *
 * Deitel (cap. 3): cada classe modela uma "coisa" do mundo real
 * com atributos (estado) e métodos (comportamento).
 */
class Pneu {

    private String marca;
    private double pressao; // em PSI (libras por polegada quadrada)

    // --- Construtor ---
    public Pneu(String marca, double pressao) {
        this.marca   = marca;
        this.pressao = pressao;
    }

    // --- Getters e Setters ---
    public String getMarca()          { return marca; }
    public void   setMarca(String m)  { this.marca = m; }

    public double getPressao()        { return pressao; }
    public void   setPressao(double p){ this.pressao = p; }

    /**
     * toString() — permite visualizar facilmente o estado do pneu.
     * Deitel (cap. 3, p. 93): sobrescrever toString() da classe Object
     * é uma boa prática — possibilita imprimir objetos diretamente
     * com System.out.println(objeto).
     */
    @Override
    public String toString() {
        return String.format("Pneu{ marca='%s', pressao=%.1f PSI }", marca, pressao);
    }
}


/**
 * ============================================================
 *  CLASSE: Motor
 * ============================================================
 *
 * Representa o motor de um automóvel, com quantidade de combustível
 * e potência em cavalos (hp — horse power).
 */
class Motor {

    private double combustivel; // em litros
    private int    potenciaHp;  // cavalos (hp)

    // --- Construtor ---
    public Motor(double combustivel, int potenciaHp) {
        this.combustivel = combustivel;
        this.potenciaHp  = potenciaHp;
    }

    // --- Getters e Setters ---
    public double getCombustivel()          { return combustivel; }
    public void   setCombustivel(double c)  { this.combustivel = c; }

    public int    getPotenciaHp()           { return potenciaHp; }
    public void   setPotenciaHp(int hp)     { this.potenciaHp = hp; }

    /**
     * Abastece o motor com uma quantidade adicional de combustível.
     * Método de negócio que encapsula a regra: nunca abastece com valor negativo.
     */
    public void abastecer(double litros) {
        if (litros > 0) {
            this.combustivel += litros;
        }
    }

    @Override
    public String toString() {
        return String.format("Motor{ potencia=%d hp, combustivel=%.2f L }",
                             potenciaHp, combustivel);
    }
}


/**
 * ============================================================
 *  CLASSE: Automovel
 * ============================================================
 *
 * Representa um automóvel composto por 4 pneus e 1 motor.
 *
 * COMPOSIÇÃO:
 *   O automóvel "é composto por" 4 pneus e 1 motor. Esses componentes
 *   não fazem sentido fora do contexto do automóvel no contexto desta
 *   modelagem — isso é composição (relacionamento "parte-todo").
 *
 *   O array Pneu[] de tamanho 4 é a representação Java da
 *   multiplicidade "1 Automovel tem exatamente 4 Pneus".
 *
 * Deitel (cap. 3, p. 88): "Em um relacionamento 'tem um', um objeto
 * de uma classe contém referências a objetos de outras classes."
 */
class Automovel {

    private String marca;
    private double quilometragem; // km rodados

    // Composição: 1 motor e exatamente 4 pneus (índices 0–3)
    private Motor motor;
    private Pneu[] pneus; // array de tamanho fixo 4

    // --- Construtor ---
    public Automovel(String marca, double quilometragem, Motor motor, Pneu[] pneus) {
        if (pneus == null || pneus.length != 4) {
            throw new IllegalArgumentException("Um automóvel deve ter exatamente 4 pneus.");
        }
        this.marca         = marca;
        this.quilometragem = quilometragem;
        this.motor         = motor;
        this.pneus         = pneus;
    }

    // --- Getters e Setters ---
    public String getMarca()               { return marca; }
    public void   setMarca(String marca)   { this.marca = marca; }

    public double getQuilometragem()       { return quilometragem; }
    public void   setQuilometragem(double km){ this.quilometragem = km; }

    public Motor  getMotor()               { return motor; }
    public void   setMotor(Motor motor)    { this.motor = motor; }

    public Pneu[] getPneus()               { return pneus; }

    /**
     * Retorna um pneu específico pelo índice (0 a 3).
     * 0 = dianteiro esquerdo, 1 = dianteiro direito,
     * 2 = traseiro esquerdo,  3 = traseiro direito.
     */
    public Pneu getPneu(int indice) {
        if (indice < 0 || indice > 3)
            throw new IllegalArgumentException("Índice de pneu inválido: " + indice);
        return pneus[indice];
    }

    /**
     * toString() — exibe de forma organizada todos os componentes do automóvel.
     * Itera sobre o array de pneus para exibir cada um individualmente.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append(String.format("  AUTOMÓVEL: %s\n", marca));
        sb.append(String.format("  Quilometragem: %.1f km\n", quilometragem));
        sb.append("  " + motor + "\n");
        sb.append("  Pneus:\n");
        String[] posicoes = {"Diant. Esq.", "Diant. Dir.", "Tras. Esq.", "Tras. Dir."};
        for (int i = 0; i < pneus.length; i++) {
            sb.append(String.format("    [%d] %s → %s\n", i, posicoes[i], pneus[i]));
        }
        sb.append("╚══════════════════════════════════════╝");
        return sb.toString();
    }
}


/**
 * ============================================================
 *  CLASSE PRINCIPAL: AutomovelMain
 * ============================================================
 */
public class AutomovelMain {

    public static void main(String[] args) {

        // 1. Cria o motor: 50L de combustível, 128 hp
        Motor motor = new Motor(50.0, 128);

        // 2. Cria os 4 pneus
        Pneu[] pneus = new Pneu[4];
        pneus[0] = new Pneu("Michelin", 32.0);  // dianteiro esquerdo
        pneus[1] = new Pneu("Michelin", 32.0);  // dianteiro direito
        pneus[2] = new Pneu("Bridgestone", 34.0); // traseiro esquerdo
        pneus[3] = new Pneu("Bridgestone", 34.0); // traseiro direito

        // 3. Instancia o automóvel composto por motor e pneus (composição)
        Automovel carro = new Automovel("Toyota Corolla", 45230.5, motor, pneus);

        // 4. Exibe as informações completas
        System.out.println(carro);

        // 5. Demonstra acesso e modificação via getters/setters
        System.out.println("\n[Abastecendo com 20L...]");
        carro.getMotor().abastecer(20.0);
        System.out.println("Combustível após abastecimento: "
            + String.format("%.2f L", carro.getMotor().getCombustivel()));

        System.out.println("\n[Calibrando pneu traseiro esquerdo para 36 PSI...]");
        carro.getPneu(2).setPressao(36.0);
        System.out.println(carro.getPneu(2));

        // 6. Exibe o automóvel após modificações
        System.out.println("\n=== Automóvel após manutenção ===");
        System.out.println(carro);
    }
}

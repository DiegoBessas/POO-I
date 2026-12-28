/**
 * Exercício 3 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Despertador — armazena dois horários (atual e de despertar)
 * usando dois objetos da classe Relogio.
 *
 * PARÂMETROS DEFAULT em Java:
 *   Java não possui parâmetros default nativos como Python. A solução
 *   idiomática é a SOBRECARGA DE CONSTRUTORES (constructor overloading):
 *   o construtor com menos parâmetros delega ao construtor completo
 *   usando a sintaxe this(...), passando o valor padrão explicitamente.
 *
 *   Deitel (cap. 3, p. 102): "Uma classe pode ter múltiplos construtores,
 *   desde que suas listas de parâmetros sejam distintas — isso é chamado
 *   de sobrecarga (overloading)."
 *
 * ASSOCIAÇÃO POR COMPOSIÇÃO:
 *   Os dois objetos Relogio são criados e "possuídos" pelo Despertador.
 *   Eles não têm sentido fora dele — isso caracteriza composição.
 */
public class Despertador {

    // --- Atributos: dois relógios ---
    private Relogio horaAtual;      // horário corrente do relógio
    private Relogio horaDespertar;  // horário configurado para o alarme

    // -------------------------------------------------------------------------
    // CONSTRUTOR COMPLETO
    // Recebe horas, minutos e segundos tanto para o horário atual quanto
    // para o horário de despertar.
    // -------------------------------------------------------------------------
    public Despertador(int hAtual,  int mAtual,  int sAtual,
                       int hDesper, int mDesper, int sDesper) {
        this.horaAtual     = new Relogio(hAtual,  mAtual,  sAtual);
        this.horaDespertar = new Relogio(hDesper, mDesper, sDesper);
    }

    // -------------------------------------------------------------------------
    // CONSTRUTOR COM PARÂMETRO "DEFAULT" SIMULADO (sobrecarga)
    //
    // Enunciado: "deverá receber apenas o horário atual - explore parâmetros
    //             default (o horário de despertar é inicializado com 00:00:00)"
    //
    // Este construtor recebe somente o horário atual e delega ao construtor
    // completo com 00:00:00 como valor padrão para o despertar.
    // -------------------------------------------------------------------------
    public Despertador(int hAtual, int mAtual, int sAtual) {
        this(hAtual, mAtual, sAtual,   // horário atual informado
             0, 0, 0);                 // despertar padrão: 00:00:00
    }

    // -------------------------------------------------------------------------
    // MÉTODOS EXIGIDOS PELO ENUNCIADO
    // -------------------------------------------------------------------------

    /**
     * Informa (altera/configura) o horário de despertar.
     * "Informar" aqui significa definir o alarme.
     */
    public void informarHoraDespertar(int hora, int minuto, int segundo) {
        horaDespertar.setHora(hora);
        horaDespertar.setMinuto(minuto);
        horaDespertar.setSegundo(segundo);
    }

    /**
     * Retorna o objeto Relogio que representa o horário atual.
     */
    public Relogio retornarHoraAtual() {
        return horaAtual;
    }

    /**
     * Retorna o objeto Relogio que representa o horário de despertar.
     */
    public Relogio retornarHoraDespertar() {
        return horaDespertar;
    }

    /**
     * Avança o relógio atual em exatamente 1 segundo.
     * Delega a operação ao método avancarSegundo() da classe Relogio —
     * princípio de delegação: cada objeto faz o que é sua responsabilidade.
     */
    public void avancarRelogio() {
        horaAtual.avancarSegundo();
    }

    /**
     * Retorna uma String com o horário atual no formato "HH:MM:SS".
     * Caso o horário atual coincida com o despertar, acrescenta "** ALARME ***".
     *
     * Deitel (cap. 3): comparar objetos pelo conteúdo (não por referência)
     * exige um método equals personalizado — aqui usamos igual() da Relogio.
     */
    public String exibirHoraAtual() {
        String horarioStr = horaAtual.toString(); // "HH:MM:SS"
        if (horaAtual.igual(horaDespertar)) {
            horarioStr += "  ** ALARME ***";
        }
        return horarioStr;
    }

    /**
     * toString() geral do despertador: exibe ambos os horários.
     */
    @Override
    public String toString() {
        return String.format("Despertador{ atual=%s | despertar=%s }",
                             horaAtual, horaDespertar);
    }
}

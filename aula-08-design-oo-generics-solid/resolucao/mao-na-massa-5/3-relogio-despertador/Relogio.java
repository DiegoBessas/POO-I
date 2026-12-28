/**
 * Exercício 3 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Relogio — representa um horário no formato HH:MM:SS.
 *
 * Esta é a classe "já conhecida" referenciada pelo enunciado.
 * O Despertador irá utilizar dois objetos Relogio: um para o
 * horário atual e outro para o horário de despertar.
 *
 * Deitel (cap. 3): a classe encapsula horas, minutos e segundos,
 * validando os valores no set para garantir consistência do estado.
 * Isso ilustra o conceito de "objeto bem formado" — nunca expõe
 * um estado inválido ao mundo exterior.
 */
public class Relogio {

    // --- Atributos ---
    private int hora;
    private int minuto;
    private int segundo;

    // --- Construtor parametrizado ---
    public Relogio(int hora, int minuto, int segundo) {
        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
    }

    // --- Construtor padrão: meia-noite (00:00:00) ---
    public Relogio() {
        this(0, 0, 0);
    }

    // --- Setters com validação ---
    public void setHora(int hora) {
        if (hora < 0 || hora > 23)
            throw new IllegalArgumentException("Hora inválida: " + hora);
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        if (minuto < 0 || minuto > 59)
            throw new IllegalArgumentException("Minuto inválido: " + minuto);
        this.minuto = minuto;
    }

    public void setSegundo(int segundo) {
        if (segundo < 0 || segundo > 59)
            throw new IllegalArgumentException("Segundo inválido: " + segundo);
        this.segundo = segundo;
    }

    // --- Getters ---
    public int getHora()   { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo(){ return segundo; }

    /**
     * Avança o relógio em exatamente 1 segundo,
     * tratando o "carry" (transbordo) de segundos → minutos → horas.
     *
     * Por exemplo: 23:59:59 avançado em 1s resulta em 00:00:00.
     */
    public void avancarSegundo() {
        segundo++;
        if (segundo > 59) {
            segundo = 0;
            minuto++;
            if (minuto > 59) {
                minuto = 0;
                hora++;
                if (hora > 23) {
                    hora = 0; // virada do dia
                }
            }
        }
    }

    /**
     * Verifica se este relógio marca exatamente o mesmo horário
     * que outro relógio passado como parâmetro.
     */
    public boolean igual(Relogio outro) {
        return this.hora   == outro.hora   &&
               this.minuto == outro.minuto &&
               this.segundo == outro.segundo;
    }

    /**
     * Representação textual no formato "HH:MM:SS".
     * Deitel (cap. 3): String.format com %02d garante que valores
     * de 1 dígito apareçam com zero à esquerda (ex.: 9 → "09").
     */
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}

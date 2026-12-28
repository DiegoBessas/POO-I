/**
 * Exercício 3 - Mão na Massa 5 | POO I - FANS
 *
 * Para compilar e executar (dentro da pasta exercicio3/):
 *   javac Relogio.java Despertador.java DespertadorMain.java
 *   java DespertadorMain
 */
public class DespertadorMain {

    public static void main(String[] args) {

        System.out.println("=== TESTE 1: Construtor com horário atual (despertar = 00:00:00 por padrão) ===");
        // Usa o construtor simplificado — despertar fica em 00:00:00
        Despertador d1 = new Despertador(14, 30, 0);
        System.out.println(d1);
        System.out.println("Hora atual: "     + d1.retornarHoraAtual());
        System.out.println("Hora despertar: " + d1.retornarHoraDespertar());

        // Configura o alarme para 14:30:03 (3 segundos à frente)
        System.out.println("\n=== TESTE 2: Configurando alarme para 14:30:03 ===");
        d1.informarHoraDespertar(14, 30, 3);
        System.out.println(d1);

        // Avança o relógio segundo a segundo e exibe — o alarme deve soar no 3º avanço
        System.out.println("\n=== TESTE 3: Avançando o relógio segundo a segundo ===");
        for (int i = 0; i < 5; i++) {
            d1.avancarRelogio();
            System.out.println(d1.exibirHoraAtual());
        }

        // Teste da virada de dia (23:59:58 → 00:00:00)
        System.out.println("\n=== TESTE 4: Virada de dia ===");
        Despertador d2 = new Despertador(23, 59, 58);
        d2.informarHoraDespertar(0, 0, 0);
        for (int i = 0; i < 3; i++) {
            d2.avancarRelogio();
            System.out.println(d2.exibirHoraAtual());
        }
    }
}

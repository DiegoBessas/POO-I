# Aula 07 — Interface gráfica com Swing

Sétima aula da disciplina de **Programação Orientada a Objetos I**. Apresenta a evolução das bibliotecas gráficas do Java (**AWT, Swing e JavaFX**) e ensina a construir janelas com **Swing**: `JFrame`, `JLabel`, `JTextField`, `JFormattedTextField` com máscara, `JComboBox`, `JButton`, posicionamento com `setBounds` e tratamento de eventos com `ActionListener`. A parte prática tem **três telas de cadastro** de complexidade crescente e uma **calculadora** com janela e botões.

## Contexto

| Item | Detalhe |
|---|---|
| Disciplina | Programação Orientada a Objetos I |
| Instituição | FANS — Faculdade de Nova Serrana |
| Período | 3º período, Engenharia de Software |
| Professor | Felipe de Paula Oliveira |
| Linguagem | Java com Swing (compilado e testado com o OpenJDK 21) |
| Material de origem | Resumo de estudo da aula (`.docx`), PDF *Criação de interfaces gráficas em Java* e quatro programas Java feitos em aula |

## Conteúdo desta pasta

```
aula-07-interface-grafica-swing/
├── README.md
├── material/                                   # originais, sem alterações
│   ├── AULA-7-resumo-de-estudo.docx
│   └── criacao-de-interfaces-graficas-em-java.pdf
├── resolucao-original/                         # os 4 programas como foram feitos na aula
├── resolucao/                                  # os 4 programas, com as correções
│   ├── InterfaceTela1.java
│   ├── InterfaceTela2.java
│   ├── InterfaceTela3.java
│   └── Calculadora.java
├── capturas/                                   # imagens das telas, geradas no teste
└── testes/
    ├── TesteInterfaces.java                    # teste automático das telas e da calculadora
    └── executar-testes.sh
```

## Conceitos

| Tecnologia | Característica |
|---|---|
| **AWT** (Java 1.0, 1995) | Primeira biblioteca; usa os componentes nativos do sistema operacional, que variam entre plataformas. Continua existindo como base do Swing |
| **Swing** (Java 1.2, 1998) | Componentes desenhados pela própria JVM, com a mesma aparência em qualquer sistema. Muito usado em sistemas corporativos e legados |
| **JavaFX** | Apresentado no resumo como a evolução natural do Swing (visual moderno, com suporte a CSS); para manutenção de sistemas existentes o Swing continua relevante |

Estrutura básica de uma janela Swing (a partir de `InterfaceTela1`):

```java
public class InterfaceTela1 extends JFrame {
  private JLabel lblNome;
  private JTextField txtNome;

  public InterfaceTela1() {
    lblNome = new JLabel("Nome");
    txtNome = new JTextField();

    setSize(400, 200);
    setTitle("Tela Inicial");
    setLayout(null);                              // posicionamento manual
    lblNome.setBounds(10, 10, 100, 25);           // x, y, largura, altura
    txtNome.setBounds(50, 10, 200, 25);
    getContentPane().add(lblNome);
    getContentPane().add(txtNome);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
  }

  public static void main(String[] args) {
    new InterfaceTela1();
  }
}
```

(O arquivo original chama `setVisible(true)` mais cedo, antes de adicionar os componentes; veja [Pontos de atenção](#pontos-de-atenção). Aqui está na ordem recomendada.)

Componentes usados nas telas:

| Componente | Para quê |
|---|---|
| `JLabel` | texto fixo (rótulos) |
| `JTextField` | campo de texto livre |
| `JFormattedTextField` + `MaskFormatter` | campo com **máscara** (`###.###.###-##` para CPF, `(##)####-####` para telefone) |
| `JComboBox` | lista suspensa (tipo de usuário, tipo sanguíneo, fator Rh, curso) |
| `JButton` | botão ("Enviar") |
| `ActionListener` | trata o clique do botão e as teclas da calculadora |

## Atividades práticas (`resolucao/`)

| Programa | O que mostra | Componentes | Captura |
|---|---|---|---|
| `InterfaceTela1` | Tela mínima: rótulo "Nome" e campo de texto | 2 | [capturas/InterfaceTela1.png](capturas/InterfaceTela1.png) |
| `InterfaceTela2` | Nome, CPF com máscara, tipo de usuário (combo) e botão Enviar | 7 | [capturas/InterfaceTela2.png](capturas/InterfaceTela2.png) |
| `InterfaceTela3` | Cadastro completo: nome, endereço, telefone, CPF, tipo sanguíneo, fator Rh, curso, contato de emergência e telefone do contato | 20 | [capturas/InterfaceTela3.png](capturas/InterfaceTela3.png) |
| `Calculadora` | Janela com visor e teclado de 16 botões (0 a 9, `+ - * /`, `C` e `=`) | — | [capturas/Calculadora.png](capturas/Calculadora.png) |

![Tela de cadastro (InterfaceTela3)](capturas/InterfaceTela3.png)

![Calculadora](capturas/Calculadora.png)

As capturas foram **geradas pelo teste automático** em um ambiente de teste (Linux com display virtual Xvfb, Java 21). No seu computador, a aparência (fontes, bordas) pode ser um pouco diferente, porque o Swing usa o *Look and Feel* do sistema.

## Correções aplicadas

`resolucao-original/` guarda os programas como foram feitos (com o fim de linha original); `resolucao/` tem as versões corrigidas, e cada ponto alterado está marcado com `// CORREÇÃO` no código. `InterfaceTela1` e `InterfaceTela2` ficaram **iguais** nas duas pastas.

### `InterfaceTela3` — rótulo cortado

O rótulo "Contato de Emergencia" tinha largura de 100 pixels e aparecia cortado ("Contato de Em..."). Foi alargado para 145 pixels e o texto passou a ter acento: **"Contato de Emergência"**.

### `Calculadora` — casos de borda

As operações normais (`7+3=`, `9-4=`, `6*7=`, `8/2=`, encadeadas, vários dígitos, divisão por zero, tecla `C`) já funcionavam. Cinco sequências de teclas pouco comuns davam resultado errado ou erro:

| Teclas | Antes | Depois |
|---|---|---|
| `+` (operador sem nenhum número) | `NumberFormatException` (campo vazio) | clique ignorado |
| `7` `+` `3` `=` `5` (dígito depois do `=`) | `10.05` (o 5 era colado ao resultado) | `5` (começa um número novo) |
| `7` `+` `+` (operador repetido) | `14.0` (recalculava com o mesmo número) | `7` (o segundo operador só substitui o primeiro) |
| `7` `+` `-` `3` `=` (troca de operador) | `11.0` | `4.0` (`7 - 3`) |
| `7` `+` `=` (`=` logo depois do operador) | `14.0` | `7` (o `=` é ignorado até haver o segundo número) |

A correção usa um marcador novo (`showingResult`) que indica que o visor está mostrando o resultado de um `=`, e três verificações antes de calcular. Para ver tudo: `diff resolucao-original/Calculadora.java resolucao/Calculadora.java`.

## Pontos de atenção

| Ponto | Observação |
|---|---|
| `InterfaceTela1` | Chama `setVisible(true)` **antes** de adicionar os componentes. Funciona (a captura mostra a tela completa), mas o recomendado é torná-la visível por último |
| Telas 2 e 3 | O botão **Enviar** ainda não tem ação: nesta aula as telas só exibem os campos. A ligação com um banco de dados aparece na aula 9 |
| Posicionamento | `setLayout(null)` com `setBounds` é simples, porém não se adapta ao redimensionar a janela; os *layout managers* (`BorderLayout`, `GridLayout`), que a calculadora usa, resolvem isso |
| Calculadora | Mostra os números como `double` (`10.0`, `4.0`) |

## Como executar e testar

Executar uma tela ou a calculadora (precisa de ambiente gráfico), a partir de `resolucao`:

```bash
javac -encoding UTF-8 *.java
java Calculadora
```

(`java InterfaceTela3`, etc., para as telas.)

Teste automático (JDK 17 ou superior; em Linux sem monitor usa o `xvfb-run`, se estiver instalado):

```bash
bash testes/executar-testes.sh            # testa a versão corrigida (resolucao/)
bash testes/executar-testes.sh original   # testa resolucao-original/ e mostra os casos que falham
bash testes/executar-testes.sh capturas   # além de testar, regrava os PNGs em capturas/
```

O teste abre cada tela, confere a quantidade de componentes, **aperta as teclas da calculadora** e compara o visor com o valor esperado. Resultado nesta máquina: **versão corrigida: 18 de 18 verificações OK; versão original: 13 de 18** (as 5 falhas são exatamente os casos de borda da tabela acima).

## Referências

- Resumo de estudo e PDF *Criação de interfaces gráficas em Java* (veja `material/`).
- DEITEL, Paul; DEITEL, Harvey. *Java: como programar*. Pearson, 2016 (componentes GUI com Swing, tratamento de eventos).

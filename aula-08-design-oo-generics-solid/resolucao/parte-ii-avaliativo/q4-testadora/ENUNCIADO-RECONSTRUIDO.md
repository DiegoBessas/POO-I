# Item 4 da Parte II — enunciado reconstruído

> **Atenção:** este texto **não é do professor**. O PDF do enunciado (`material/parte-ii-avaliativo-nota-2-enunciado.pdf`) termina no meio da frase do item 4 (*"Crie uma classe de Testadora para todos os seus projetos com o método main. Neste método:"*), e o restante não está no arquivo. O que segue é uma **reconstrução por dedução** a partir da classe `Testadora` da resolução de referência (`Testadora.java` nesta pasta) e do que ela faz. Serve só para estudo.

## Reconstrução

**4)** Crie uma classe de `Testadora` para todos os seus projetos com o método `main`. Neste método:

- **Projeto 1 (ingressos):** crie objetos de `Normal`, `VIP`, `CamaroteInferior` e `CamaroteSuperior`, guarde-os em um *array* do tipo `Ingresso` e percorra-o chamando `imprimeValor()` em cada um (polimorfismo). Em seguida, imprima a localização do `CamaroteInferior` e o valor total do `CamaroteSuperior`.
- **Projeto 2 (imóveis):** crie um objeto `Novo` e um `Velho`, guarde-os em um *array* do tipo `Imovel` e imprima as informações de cada um. Depois, imprima o adicional do imóvel novo e o desconto do imóvel antigo.
- **Projeto 3 (pessoas):** crie uma `Rica`, uma `Pobre` e uma `Miseravel`, guarde-as em um *array* de `Pessoa` e imprima cada uma. Depois, chame o comportamento específico de cada tipo (`fazCompras()`, `trabalha()` e `mendiga()`).

## Saída produzida pela `Testadora`

Está em `testes/saida-esperada-parte-ii-testadora.txt`, na pasta de testes da aula.

class Pessoa:
    # Método Construtor: Inicializa os atributos quando o objeto é criado
    def __init__(self, nome, idade, peso, altura):
        self.nome = nome
        self.idade = idade
        self.peso = peso
        self.altura = altura

    # Método Envelhecer (com a regra de negócio)
    def envelhecer(self):
        # Verifica se tem menos de 21 anos antes de mudar a idade
        if self.idade < 21:
            self.crescer(0.5) # Reutiliza o método crescer
        
        self.idade += 1 # Aumenta a idade em 1 ano

    # Métodos simples de comportamento
    def engordar(self, quilos):
        self.peso += quilos

    def emagrecer(self, quilos):
        self.peso -= quilos

    def crescer(self, centimetros):
        self.altura += centimetros

# --- Testando o Código (Instanciação) ---
# Criando um objeto (Pessoa chamada João, 19 anos)
p1 = Pessoa("João", 19, 70.0, 170.0)

print(f"Antes: {p1.nome}, Idade: {p1.idade}, Altura: {p1.altura}")

# João envelhece (vai para 20 anos, deve crescer 0.5)
p1.envelhecer()
print(f"Depois 1 ano: Idade: {p1.idade}, Altura: {p1.altura}")

# João envelhece (vai para 21 anos, deve crescer 0.5)
p1.envelhecer()
print(f"Depois 2 anos: Idade: {p1.idade}, Altura: {p1.altura}")

# João envelhece (vai para 22 anos, NÃO deve crescer)
p1.envelhecer()
print(f"Depois 3 anos: Idade: {p1.idade}, Altura: {p1.altura}")
package entities;

public class OutsourcedEmployee extends Employee {
    private Double additionalCharge;

    public OutsourcedEmployee() {
        super();
    }

    public OutsourcedEmployee(String name, Integer hours, Double valuePerHour, Double additionalCharge) {
        super(name, hours, valuePerHour); // Chama o construtor da superclasse
        this.additionalCharge = additionalCharge;
    }

    public Double getAdditionalCharge() { return additionalCharge; }
    public void setAdditionalCharge(Double additionalCharge) { this.additionalCharge = additionalCharge; }

    @Override
    public Double payment() {
        // CORREÇÃO: na versão clássica deste exercício, o funcionário terceirizado recebe o pagamento base
        // mais 110% da despesa adicional. O código original somava apenas 100% (super.payment() + additionalCharge),
        // apesar de o comentário mencionar os 110%.
        return super.payment() + 1.1 * additionalCharge;
    }
}
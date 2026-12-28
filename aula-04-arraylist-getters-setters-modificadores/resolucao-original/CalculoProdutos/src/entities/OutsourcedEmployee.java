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
        // Geralmente, funcionários terceirizados recebem um bônus (ex: 110% da despesa adicional)
        // Aqui, está em consideração o pagamento base mais a despesa adicional
        return super.payment() + additionalCharge;
    }
}
package entities;

public class OutsourcedEmployee extends Employee {
    private Double additionalCharge;

    public OutsourcedEmployee() {
        super();
    }

    public OutsourcedEmployee(String name, Integer hours, Double valuePerHour, Double additionalCharge) {
        super(name, hours, valuePerHour); // Calls the superclass constructor
        this.additionalCharge = additionalCharge;
    }

    public Double getAdditionalCharge() { return additionalCharge; }
    public void setAdditionalCharge(Double additionalCharge) { this.additionalCharge = additionalCharge; }

    @Override
    public Double payment() {
        // Outsourced employees usually receive a bonus (ex: 110% of additional charge)
        // Here, base payment plus additional charge is considered
        return super.payment() + additionalCharge;
    }
}
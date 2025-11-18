package laundry.model;

public class Kiloan extends LaundryItem {
    private double weight; // dalam KG
    private static final double PRICE_PER_KG = 7000;

    public Kiloan(String name, double weight) {
        super(name);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public double calculatePrice() {
        return weight * PRICE_PER_KG;
    }

    public Object getId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

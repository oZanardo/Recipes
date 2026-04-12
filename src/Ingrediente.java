import javax.lang.model.element.Name;

public class Ingrediente {
    private String Name;
    private float Price;
    private double TotalQuantity, Quantity;

    public Ingrediente(String name, float price, double totalQuantity, double quantity) {
        Name = name;
        Price = price;
        TotalQuantity = totalQuantity;
        Quantity = quantity;
    }

    private double Value = (TotalQuantity/Price) * Quantity;

    public double getValue() {
        return Value;
    }
    public String getName(){return Name;}


}


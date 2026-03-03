import java.io.Serializable;

public class ElectronicProduct extends Product  {
    private int warrantyMonths;

    public ElectronicProduct(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public ElectronicProduct(String id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    double calculateFinalPrice() {
        if (warrantyMonths > 12) {
            return price + 1000000;
        }
        return price;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Warranty Months: " + warrantyMonths);
    }
}

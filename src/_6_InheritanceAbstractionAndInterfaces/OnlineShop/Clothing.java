package _6_InheritanceAbstractionAndInterfaces.OnlineShop;

class Clothing extends Product implements Discountable {
    Clothing(String name, double price) {
        super(name, price);
    }

    @Override
    double calculateFinalPrice() {
        // adding 10% VAT (Value-Added Tax)
        return getPrice() + (0.10 * getPrice());
    }

    @Override
    public void applyDiscount(double percentage) {
        setPrice(getPrice() - (getPrice() * (percentage / 100)));
    }
}